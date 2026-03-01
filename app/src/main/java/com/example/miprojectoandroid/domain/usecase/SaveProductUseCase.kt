package com.example.miprojectoandroid.domain.usecase

import com.example.miprojectoandroid.data.repository.ProductFirestoreRepository
import com.example.miprojectoandroid.domain.model.Product


class SaveProductUseCase (private val productFirestoreRepository: ProductFirestoreRepository) {
    suspend operator fun invoke(product: Product): Boolean {
        return productFirestoreRepository.save(product)
    }
}