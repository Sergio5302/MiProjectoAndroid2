package com.example.miprojectoandroid.presentation.navigation

sealed class Screen(val route: String) {
    data object Register : Screen("register")
    data object Login : Screen("login")
    data object Products : Screen("products")
    data object Create : Screen("create")

    data object Edit : Screen("edit/{id}") {
        fun createRoute(id: String) = "edit/$id"
    }
}