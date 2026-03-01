package com.example.miprojectoandroid.domain.usecase

import com.example.miprojectoandroid.data.repository.ProductFirestoreRepository
import com.example.miprojectoandroid.domain.model.Product
import kotlinx.coroutines.flow.Flow

class GetProductsUseCase (private val productFirestoreRepository: ProductFirestoreRepository) {
    operator fun invoke(): Flow<List<Product>> {
        return productFirestoreRepository.list()
    }
}