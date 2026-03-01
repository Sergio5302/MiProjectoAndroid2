package com.example.miprojectoandroid.presentation.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.example.miprojectoandroid.domain.model.Product
import com.example.miprojectoandroid.presentation.viewmodel.ProductsViewModel
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.FloatingActionButton
import androidx.compose.ui.graphics.Color
import androidx.navigation.NavController
import com.example.miprojectoandroid.presentation.navigation.Screen
import com.example.miprojectoandroid.presentation.ui.components.MenuDeAcciones
import org.koin.androidx.compose.koinViewModel

@Composable
fun ProductsScreen(
    navController: NavController,
    productsViewModel: ProductsViewModel = koinViewModel ()
) {
    val products by productsViewModel.products.collectAsState()

    Scaffold(
        topBar = {
            MenuDeAcciones(navController)
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { navController.navigate(Screen.Create.route) },
                containerColor = Color.Black
            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "Boton para crear un producto",
                    tint = Color.White
                )
            }
        }
    ) { innerPadding ->
        Column(
            Modifier
                .padding(innerPadding)
                .padding(16.dp)
        ) {
            Text("Listado de productos")
            Spacer(modifier = Modifier.height(16.dp))
            LazyColumn {
                items(products) { product ->
                    key(product) {
                        ProductCard(product = product, productsViewModel = productsViewModel,navController)
                    }
                }
            }
        }
    }
}

@Composable
fun ProductCard(product: Product, productsViewModel: ProductsViewModel,navController: NavController) {
    var expanded by remember { mutableStateOf(false) }
    var showDialog by remember { mutableStateOf(false) }
    Card(
        modifier = Modifier
            .fillMaxWidth(),
        onClick = {
            expanded = !expanded
        }
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            if (!expanded) {
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.ExpandMore,
                        contentDescription = "Expandir"
                    )
                    Text(product.name)
                }
            } else {
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.ExpandLess,
                        contentDescription = "Contraer"
                    )
                    Text(product.name)
                }

                Row(modifier = Modifier.height(IntrinsicSize.Min)) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(product.description)
                    }
                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxHeight(),
                        verticalArrangement = Arrangement.SpaceEvenly
                    ) {
                        IconButton(onClick = { showDialog = true }) {
                            Icon(
                                imageVector = Icons.Default.Delete,
                                contentDescription = "Icono de eliminar"
                            )
                        }
                        IconButton(onClick = {navController.navigate(Screen.Edit.createRoute(product.id)) }) {
                            Icon(
                                imageVector = Icons.Default.Edit,
                                contentDescription = "Icono de editar"
                            )
                        }
                    }
                }
            }
            if (showDialog) {
                AlertDialog(
                    onDismissRequest = { showDialog = false },
                    title = { Text(text = "Cuidado") },
                    text = { Text("¿Desea eliminar permanentemente este producto?.") },
                    confirmButton = {
                        Button(onClick = { productsViewModel.removeProduct(product.id) }) {
                            Text("Aceptar")
                        }
                    },
                    dismissButton = {
                        Button(onClick = { showDialog = false }) {
                            Text("Cancelar")
                        }
                    }
                )
            }
        }
    }
}