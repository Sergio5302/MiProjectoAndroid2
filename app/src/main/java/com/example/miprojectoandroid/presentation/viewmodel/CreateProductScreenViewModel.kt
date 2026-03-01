package com.example.miprojectoandroid.presentation.viewmodel

import androidx.compose.material3.SnackbarHostState
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.NavController
import com.example.miprojectoandroid.domain.model.Product
import com.example.miprojectoandroid.domain.usecase.SaveProductUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class CreateProductViewModel (
    private val  saveProductUseCase: SaveProductUseCase): ViewModel() {
    private val _product = MutableStateFlow(
        Product("", "", "",0,0)
    )
    val product: StateFlow<Product> = _product

    fun setProduct(product: Product) {
        _product.value = product
    }
    fun setName(name: String) {
        _product.value = _product.value.copy(name = name)
    }

    fun setDescription(description: String) {
        _product.value = _product.value.copy(description = description)
    }

    fun setPrice(price: Int) {
        _product.value = _product.value.copy(price = price)
    }

    fun setQuantity(quantity: Int) {
        _product.value = _product.value.copy(quantity = quantity)
    }

    fun save(navController: NavController, snackbarHostState: SnackbarHostState) {
        viewModelScope.launch {
            if (saveProductUseCase(product.value)) {
                navController.popBackStack()
            } else {
                snackbarHostState.showSnackbar("Error al guardar el producto")
            }
        }
    }
}