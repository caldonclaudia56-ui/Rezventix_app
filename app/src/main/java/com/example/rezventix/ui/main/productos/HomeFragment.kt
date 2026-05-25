package com.example.rezventix.ui.main.productos

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.rezventix.R

class HomeFragment : Fragment() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: ProductAdapter

    private val listaProducto = listOf(
        Producto(
            nombre = "Festival de Música Verano 2026",
            fecha = "15 Jun 2026",
            hora = "7:00 PM",
            lugar = "Estadio Nacional",
            imagen = R.drawable.im_prueba,
            precio = "$85.00",
            rating = "4.8",
            categoria = R.string.categoria_musica
        ),
        Producto(
            nombre = "Concierto Electrónico Night",
            fecha = "20 Jul 2026",
            hora = "9:00 PM",
            lugar = "Arena Central",
            imagen = R.drawable.im_prueba_dos,
            precio = "$95.00",
            rating = "4.5",
            categoria = R.string.categoria_musica
        )
    )

    override fun onCreateView (
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_home, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        recyclerView = view.findViewById(R.id.recycler_eventos_destacados)

        // ✅ LinearLayoutManager vertical — funciona perfecto dentro de NestedScrollView
        // Cambia a GridLayoutManager(requireContext(), 2) si quieres 2 columnas
        recyclerView.layoutManager = LinearLayoutManager(requireContext())

        // ✅ CLAVE: deshabilitar scroll propio del RecyclerView
        // para que el NestedScrollView maneje todo el scroll
        recyclerView.isNestedScrollingEnabled = false

        adapter = ProductAdapter(listaProducto)
        recyclerView.adapter = adapter
    }
}