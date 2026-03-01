package com.example.miprojectoandroid.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.miprojectoandroid.domain.model.Product
import com.example.miprojectoandroid.domain.usecase.DeleteProductUseCase
import com.example.miprojectoandroid.domain.usecase.GetProductsUseCase
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class ProductsViewModel(
    private val getProductsUseCase: GetProductsUseCase,
    private val deleteProductUseCase: DeleteProductUseCase
) : ViewModel() {
    private val _products = getProductsUseCase()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())
    val products: StateFlow<List<Product>> = _products

    fun removeProduct(id: String) {
        viewModelScope.launch {
            deleteProductUseCase(id)
        }
    }
}