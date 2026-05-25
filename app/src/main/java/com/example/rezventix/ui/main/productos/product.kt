package com.example.rezventix.ui.main.productos

data class Producto (
    val nombre: String,
    val fecha: String,
    val hora: String,
    val lugar: String,
    val imagen: Int,
    val precio: String,
    val rating: String = "4.8",
    val categoria: Int? = null  // Opcional: R.string.categoria_musica, etc.
)