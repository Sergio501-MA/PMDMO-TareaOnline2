package com.example.tareanonline

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.tareanonline.databinding.ItemWebBinding

// Adapter del RecyclerView: crea las celdas (ViewHolder) y rellena cada una con su Web
class WebAdapter(
    private val webs: List<Web>,
    private val onClick: (Web) -> Unit
) : RecyclerView.Adapter<WebAdapter.WebViewHolder>() {

    class WebViewHolder(val binding: ItemWebBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): WebViewHolder {
        val binding = ItemWebBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return WebViewHolder(binding)
    }

    override fun getItemCount(): Int = webs.size

    override fun onBindViewHolder(holder: WebViewHolder, position: Int) {
        val web = webs[position]
        holder.binding.tvNombre.text = web.nombre
        holder.binding.tvEnlace.text = web.enlace
        holder.binding.ivIcono.setImageResource(web.icono)
        holder.binding.root.setOnClickListener { onClick(web) }
    }
}
