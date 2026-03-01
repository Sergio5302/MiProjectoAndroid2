package com.example.miprojectoandroid.domain.usecase

import com.example.miprojectoandroid.data.repository.ProductFirestoreRepository


class DeleteProductUseCase (private val productFirestoreRepository: ProductFirestoreRepository) {
    suspend operator fun invoke(id: String): Boolean {
        return productFirestoreRepository.delete(id)
    }
}