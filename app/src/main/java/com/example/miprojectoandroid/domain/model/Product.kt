package com.example.miprojectoandroid.domain.model

import com.google.firebase.firestore.DocumentId

data class Product(
    @DocumentId val id: String = "",
    val name: String,
    val description: String,
    val quantity: Int,
    val price: Int
) {
    constructor() : this(name = "", description = "", quantity = 0, price = 0)
}