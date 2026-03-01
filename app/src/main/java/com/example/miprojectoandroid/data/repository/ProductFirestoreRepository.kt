package com.example.miprojectoandroid.data.repository

import com.example.miprojectoandroid.domain.model.Product
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await


class ProductFirestoreRepository(val firestore: FirebaseFirestore) {

    private val productsCollection = firestore.collection("products")

    fun list(): Flow<List<Product>> {
        return queryForList(
            productsCollection,
            Product::class.java
        )
    }

    suspend fun save(product: Product): Boolean {
        return try {
            if (product.id.isEmpty() || product.id == "0") {
                productsCollection.add(product).await()
            } else {
                productsCollection.document(product.id).set(product).await()
            }
            true
        } catch (e: Exception) {
            e.printStackTrace()
            false
        }
    }

    suspend fun delete(id: String): Boolean {
        return try {
            productsCollection.document(id).delete().await()
            true
        } catch (e: Exception) {
            e.printStackTrace()
            false
        }
    }

    private fun <T> queryForList(query: Query, clazz: Class<T>): Flow<List<T>> {
        return callbackFlow {

            val listener = query
                .addSnapshotListener { snapshots, error ->
                    if (error != null) {
                        close(error)
                        return@addSnapshotListener
                    }

                    val items = snapshots?.documents?.mapNotNull { doc ->
                        doc.toObject(clazz)

                    } ?: emptyList()

                    trySend(items)
                }

            awaitClose { listener.remove() }
        }
    }
}