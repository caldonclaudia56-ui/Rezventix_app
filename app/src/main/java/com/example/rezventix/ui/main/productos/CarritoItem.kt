package com.example.rezventix.ui.main.productos.model

data class CarritoItem(
    val id: Int,
    val nombre: String,
    val descripcion: String,
    val precio: Double,
    val imagenUrl: String,
    var cantidad: Int = 1
) {
    val subtotal: Double get() = precio * cantidad
}
