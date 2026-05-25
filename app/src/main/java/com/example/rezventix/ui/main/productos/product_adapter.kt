package com.example.rezventix.ui.main.productos

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.RecyclerView
import com.example.rezventix.R

class ProductAdapter(
    private val productos: List<Producto>
) : RecyclerView.Adapter<ProductAdapter.ProductViewHolder>() {

    inner class ProductViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imagen: ImageView = itemView.findViewById(R.id.imgEvento)
        val titulo: TextView = itemView.findViewById(R.id.txtEventoTitulo)
        val fecha: TextView = itemView.findViewById(R.id.txtEventoFecha)
        val lugar: TextView = itemView.findViewById(R.id.txtEventoLugar)
        val precio: TextView = itemView.findViewById(R.id.txtEventoPrecio)
        val rating: TextView = itemView.findViewById(R.id.txtEventoRating)
        val categoria: TextView = itemView.findViewById(R.id.txtCategoria)
        val btnReservar: TextView = itemView.findViewById(R.id.btnReservar)
        val btnFavorito: ImageView = itemView.findViewById(R.id.btnFavorito)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProductViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_product, parent, false)
        return ProductViewHolder(view)
    }

    override fun getItemCount(): Int = productos.size

    override fun onBindViewHolder(holder: ProductViewHolder, position: Int) {
        val producto = productos[position]

        // Imagen
        holder.imagen.setImageResource(producto.imagen)

        // Textos — el precio ya incluye "$" en el objeto Producto, no se duplica
        holder.titulo.text = producto.nombre
        holder.fecha.text = producto.fecha
        holder.lugar.text = producto.lugar
        holder.precio.text = producto.precio
        holder.rating.text = producto.rating

        // Categoría desde strings.xml si se definió, si no muestra valor por defecto
        holder.categoria.text = if (producto.categoria != null) {
            holder.itemView.context.getString(producto.categoria)
        } else {
            holder.itemView.context.getString(R.string.categoria_musica)
        }

        // Botón reservar
        holder.btnReservar.setOnClickListener {
            // TODO: navegar al detalle del evento o abrir flujo de reserva
        }

        // Botón favorito
        holder.btnFavorito.setOnClickListener {
            // TODO: guardar en favoritos
         }
    }
}

// TODO: Rename parameter arguments, choose names that match
// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

/**
 * A simple [androidx.fragment.app.Fragment] subclass.
 * Use the [CarritoFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class CarritoFragment : Fragment() {
    // TODO: Rename and change types of parameters
    private var param1: String? = null
    private var param2: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            param1 = it.getString(ARG_PARAM1)
            param2 = it.getString(ARG_PARAM2)
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_carrito, container, false)
    }

    companion object {
        /**
         * Use this factory method to create a new instance of
         * this fragment using the provided parameters.
         *
         * @param param1 Parameter 1.
         * @param param2 Parameter 2.
         * @return A new instance of fragment CarritoFragment.
         */
        // TODO: Rename and change types and number of parameters
        @JvmStatic
        fun newInstance(param1: String, param2: String) =
            CarritoFragment().apply {
                arguments = Bundle().apply {
                    putString(ARG_PARAM1, param1)
                    putString(ARG_PARAM2, param2)
                }
            }
    }
}