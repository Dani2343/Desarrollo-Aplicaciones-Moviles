package com.example.actividad2.Activities.UI.Main.Productos

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.actividad2.R

// Usamos nombres únicos para los datos
data class ItemDeVenta(
    val nombre: String,
    val precio: String,
    val imagen: Int
)

// Cambiamos el nombre de la clase para que NO sea igual a ningún otro archivo
class FragmentoSeccionProductos : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Creamos el RecyclerView por código para saltarnos errores de XML
        val rv = RecyclerView(requireContext())
        rv.layoutManager = GridLayoutManager(requireContext(), 2)

        val lista = listOf(
            ItemDeVenta("Mouse Gamer VSG", "$139.900", R.drawable.mousegamervsgaquilaai),
            ItemDeVenta("Redragon Kumara K552", "$165.000", R.drawable.redragonkumarak552),
            ItemDeVenta("Logitech G332", "$195.000", R.drawable.logitechg332),
            ItemDeVenta("GameSir T4 Pro", "$145.000", R.drawable.gamesirt4pro)
        )

        rv.adapter = AdaptadorDeVenta(lista)
        return rv
    }

    // Adaptador interno con nombre único
    inner class AdaptadorDeVenta(private val lista: List<ItemDeVenta>) :
        RecyclerView.Adapter<AdaptadorDeVenta.ViewHolder>() {

        inner class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
            val nombre: TextView = view.findViewById(R.id.txt_nombre)
            val precio: TextView = view.findViewById(R.id.txt_precio)
            val imagen: ImageView = view.findViewById(R.id.img_producto)
        }

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
            // Usamos tu diseño azul (fragment_productos.xml)
            return ViewHolder(LayoutInflater.from(parent.context)
                .inflate(R.layout.fragment_productos, parent, false))
        }

        override fun onBindViewHolder(holder: ViewHolder, position: Int) {
            val item = lista[position]
            holder.nombre.text = item.nombre
            holder.precio.text = item.precio
            holder.imagen.setImageResource(item.imagen)
        }

        override fun getItemCount(): Int = lista.size
    }
}