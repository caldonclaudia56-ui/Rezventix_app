package com.example.rezventix.ui.main.productos

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.rezventix.R
import com.example.rezventix.ui.main.productos.adapter.CarritoAdapter
import com.example.rezventix.ui.main.productos.model.CarritoItem

class carritoFragment : Fragment() {

    private lateinit var recyclerCarrito: RecyclerView
    private lateinit var layoutVacio: LinearLayout
    private lateinit var txtSubtotal: TextView
    private lateinit var txtDescuento: TextView
    private lateinit var txtTotal: TextView
    private lateinit var txtBadge: TextView
    private lateinit var btnPagar: TextView

    private lateinit var adapter:  CarritoAdapter

    private val itemsCarrito = mutableListOf(
        CarritoItem(1, "Producto Premium",    "Talla M · Color Azul",  45000.0, "", 1),
        CarritoItem(2, "Accesorio Especial",  "Unidad · Negro",        32000.0, "", 2),
        CarritoItem(3, "Servicio Express",    "1 hora · Domicilio",    55000.0, "", 1),
    )

    private val DESCUENTO_FIJO = 10000.0  // Reemplaza con tu lógica de descuentos

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? = inflater.inflate(R.layout.fragment_carrito, container, false)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        layoutVacio     = view.findViewById(R.id.layoutCarritoVacio)
        txtSubtotal     = view.findViewById(R.id.txtSubtotal)
        txtDescuento    = view.findViewById(R.id.txtDescuento)
        txtTotal        = view.findViewById(R.id.txtTotal)

        // Adapter
        adapter = CarritoAdapter(
            items              = itemsCarrito,
            onCantidadCambiada = { actualizarResumen() },
            onItemEliminado    = { actualizarResumen() }
        )

        recyclerCarrito.layoutManager = LinearLayoutManager(requireContext())
        recyclerCarrito.adapter = adapter

        actualizarResumen()

        btnPagar.setOnClickListener {
            // TODO: navegar a pantalla de pago
        }
    }

    private fun actualizarResumen() {
        val subtotal = itemsCarrito.sumOf { it.subtotal }
        val descuento = if (itemsCarrito.isEmpty()) 0.0 else DESCUENTO_FIJO
        val total = subtotal - descuento

        txtSubtotal.text  = "$ %,.0f".format(subtotal)
        txtDescuento.text = "- $ %,.0f".format(descuento)
        txtTotal.text     = "$ %,.0f".format(total.coerceAtLeast(0.0))
        txtBadge.text     = itemsCarrito.sumOf { it.cantidad }.toString()

        // Mostrar/ocultar estado vacío
        val hayItems = itemsCarrito.isNotEmpty()
        recyclerCarrito.visibility = if (hayItems) View.VISIBLE else View.GONE
        layoutVacio.visibility     = if (hayItems) View.GONE    else View.VISIBLE
    }
}