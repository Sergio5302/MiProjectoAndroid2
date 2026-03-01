package com.example.miprojectoandroid.presentation.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.miprojectoandroid.presentation.ui.components.MenuDeAcciones
import com.example.miprojectoandroid.presentation.viewmodel.CreateProductViewModel
import org.koin.androidx.compose.koinViewModel


@Composable
fun CreateProductScreen(
    navController: NavController,
    createProductViewModel: CreateProductViewModel = koinViewModel ()
) {
    val product by createProductViewModel.product.collectAsState()
    val snackbarHostState = remember { SnackbarHostState() }


    Scaffold(topBar = {
        MenuDeAcciones(navController)
    }) { innerPadding ->
        Column(
            Modifier
                .padding(innerPadding)
                .padding(24.dp)
        ) {
            Text(
                "Crear un producto",
                fontSize = 24.sp,
                color = MaterialTheme.colorScheme.onBackground,
                modifier = Modifier.padding(bottom = 16.dp)
            )

            TextField(
                modifier = Modifier.fillMaxWidth(),
                value = product.name,
                label = { Text("Nombre") },
                onValueChange = {
                    createProductViewModel.setName(it)
                }
            )
            Spacer(modifier = Modifier.height(16.dp))

            TextField(
                modifier = Modifier.fillMaxWidth(),
                value = product.description,
                label = { Text("Descripcion") },
                onValueChange = {
                    createProductViewModel.setDescription(it)
                }
            )
            Spacer(modifier = Modifier.height(16.dp))

            TextField(
                modifier = Modifier.fillMaxWidth(),
                value = product.price.toString(),
                label = { Text("Precio") },
                onValueChange = { newValue ->
                    val quantityInt = newValue.toIntOrNull() ?: 0
                    createProductViewModel.setPrice(quantityInt)
                }
            )
            Spacer(modifier = Modifier.height(16.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {

                Button(
                    onClick = { navController.popBackStack() },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.Black
                    )
                ) {
                    Text("Cancelar")
                }
                Button(
                    onClick = { createProductViewModel.save(navController,snackbarHostState)},
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.Black
                    )
                ) {
                    Text("Guardar")
                }
            }
        }
    }
}