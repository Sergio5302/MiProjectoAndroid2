package com.example.miprojectoandroid.presentation.ui.screens

import androidx.compose.runtime.Composable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.miprojectoandroid.presentation.viewmodel.CreateProductViewModel
import com.example.miprojectoandroid.presentation.viewmodel.ProductsViewModel
import org.koin.androidx.compose.koinViewModel

@Composable
fun EditProductScreen(
    navController: NavController,
    id: String?,
    productsViewModel: ProductsViewModel = koinViewModel (),
    createProductViewModel: CreateProductViewModel = koinViewModel()
) {
    val products by productsViewModel.products.collectAsState()
    val productToEdit by createProductViewModel.product.collectAsState()
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(id, products) {
        products.find { it.id == id }?.let {
            createProductViewModel.setProduct(it)
        }
    }

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { innerPadding ->
        Column(
            Modifier
                .padding(innerPadding)
                .padding(24.dp)
        ) {
            Text(
                text = "Edit Item : $id",
                style = MaterialTheme.typography.headlineMedium,
                textDecoration = TextDecoration.Underline
            )
            Spacer(modifier = Modifier.height(16.dp))

            TextField(
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Nombre", color = Color.DarkGray) },
                value = productToEdit.name,
                onValueChange = { createProductViewModel.setName(it) }
            )
            Spacer(modifier = Modifier.height(10.dp))

            TextField(
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Descripción", color = Color.DarkGray) },
                value = productToEdit.description,
                onValueChange = { createProductViewModel.setDescription(it) }
            )
            Spacer(modifier = Modifier.height(10.dp))

            TextField(
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Stock", color = Color.DarkGray) },
                value = productToEdit.quantity.toString(),
                onValueChange = { it.toIntOrNull()?.let { stock -> createProductViewModel.setQuantity(stock) } }
            )
            Spacer(modifier = Modifier.height(10.dp))

            TextField(
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Precio", color = Color.DarkGray) },
                value = productToEdit.price.toString(),
                onValueChange = { it.toIntOrNull()?.let { price -> createProductViewModel.setPrice(price) } }
            )
            Spacer(modifier = Modifier.height(10.dp))



            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                Button(
                    onClick = { navController.popBackStack() },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.Black,
                        contentColor = Color.White
                    )
                ) {
                    Text("Cancelar")
                }

                Button(
                    onClick = {createProductViewModel.save(navController,snackbarHostState) },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.Black,
                        contentColor = Color.White
                    )
                ) {
                    Text("Guardar")
                }
            }
        }
    }
}