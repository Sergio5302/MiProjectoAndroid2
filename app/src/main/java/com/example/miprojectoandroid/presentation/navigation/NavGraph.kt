package com.example.miprojectoandroid.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.miprojectoandroid.presentation.ui.screens.CreateProductScreen
import com.example.miprojectoandroid.presentation.ui.screens.EditProductScreen
import com.example.miprojectoandroid.presentation.ui.screens.LoginScreen
import com.example.miprojectoandroid.presentation.ui.screens.ProductsScreen
import com.example.miprojectoandroid.presentation.ui.screens.RegisterScreen

@Composable
fun NavGraph(startDestination: String = Screen.Login.route) {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = startDestination) {
        composable(Screen.Login.route) {
            LoginScreen(navController)
        }
        composable(Screen.Register.route) {
            RegisterScreen(navController)
        }
        composable(Screen.Products.route) {
            ProductsScreen(navController)
        }
        composable(Screen.Create.route) {
            CreateProductScreen(navController)
        }
        composable(Screen.Edit.route) { backStackEntry ->
            val id = backStackEntry.arguments?.getString("id")
            EditProductScreen(navController, id)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun NavGraphPreview() {
    NavGraph()
}