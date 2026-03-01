package com.example.miprojectoandroid.di

import com.example.miprojectoandroid.data.repository.ProductFirestoreRepository
import com.example.miprojectoandroid.domain.usecase.DeleteProductUseCase
import com.example.miprojectoandroid.domain.usecase.GetProductsUseCase
import com.example.miprojectoandroid.domain.usecase.SaveProductUseCase
import com.example.miprojectoandroid.presentation.viewmodel.CreateProductViewModel
import com.example.miprojectoandroid.presentation.viewmodel.ProductsViewModel
import com.google.firebase.firestore.FirebaseFirestore
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val appModule = module {
    single { FirebaseFirestore.getInstance() }
    single { ProductFirestoreRepository(get()) }
    factory { GetProductsUseCase(get()) }
    factory { DeleteProductUseCase(get()) }
    factory { SaveProductUseCase(get()) }
    viewModel { ProductsViewModel(get(), get()) }
    viewModel { CreateProductViewModel(get()) }
}