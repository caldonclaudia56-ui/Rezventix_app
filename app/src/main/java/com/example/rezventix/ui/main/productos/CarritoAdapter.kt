package com.example.rezventix.ui.main.productos.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.rezventix.R
import com.example.rezventix.ui.main.productos.model.CarritoItem

class CarritoAdapter(
    private val items: MutableList<CarritoItem>,
    private val onCantidadCambiada: () -> Unit,
    private val onItemEliminado: (position: Int) -> Unit
) : RecyclerView.Adapter<CarritoAdapter.CarritoViewHolder>() {

    inner class CarritoViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val imgProducto: ImageView     = view.findViewById(R.id.imgEvento1)
        val txtNombre: TextView        = view.findViewById(R.id.txtTituloEvento1)
        val txtPrecio: TextView        = view.findViewById(R.id.txtPrecioEvento1)
        val txtCantidad: TextView      = view.findViewById(R.id.txtCantidad1)
        val btnSumar: TextView         = view.findViewById(R.id.btnSumar1)
        val btnRestar: TextView        = view.findViewById(R.id.btnRestar1)
        val btnEliminar: ImageView     = view.findViewById(R.id.btnEliminar1)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CarritoViewHolder  {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_carrito, parent, false)
        return CarritoViewHolder(view)
    }

    override fun onBindViewHolder(holder: CarritoViewHolder, position: Int) {
        val item = items[position]

        holder.txtNombre.text      = item.nombre
        holder.txtPrecio.text      = formatearPrecio(item.subtotal)
        holder.txtCantidad.text    = item.cantidad.toString()

        // Cargar imagen con Glide (si lo tienes) o dejar placeholder
        // Glide.with(holder.itemView).load(item.imagenUrl).into(holder.imgProducto)

        holder.btnSumar.setOnClickListener {
            item.cantidad++
            holder.txtCantidad.text = item.cantidad.toString()
            holder.txtPrecio.text   = formatearPrecio(item.subtotal)
            onCantidadCambiada()
        }

        holder.btnRestar.setOnClickListener {
            if (item.cantidad > 1) {
                item.cantidad--
                holder.txtCantidad.text = item.cantidad.toString()
                holder.txtPrecio.text   = formatearPrecio(item.subtotal)
                onCantidadCambiada()
            }
        }

        holder.btnEliminar.setOnClickListener {
            val pos = holder.adapterPosition
            if (pos != RecyclerView.NO_ID.toInt()) {
                items.removeAt(pos)
                notifyItemRemoved(pos)
                notifyItemRangeChanged(pos, items.size)
                onItemEliminado(pos)
            }
        }
    }

    override fun getItemCount(): Int = items.size

    private fun formatearPrecio(valor: Double): String {
        return "$ %,.0f".format(valor)
    }
}
