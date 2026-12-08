package com.example.tareanonline

import android.os.Bundle
import android.widget.EditText
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.ItemTouchHelper
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.tareanonline.databinding.ActivityEjercicio2Binding

class Ejercicio2Activity : AppCompatActivity() {

    private lateinit var binding: ActivityEjercicio2Binding
    private lateinit var adapter: WebAdapter
    private val webs = DatosWebs.webs
    private val iconos = listOf(
        R.drawable.icon_web1, R.drawable.icon_web2, R.drawable.icon_web3, R.drawable.icon_web4
    )
    private var contadorIconos = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityEjercicio2Binding.inflate(layoutInflater)
        setContentView(binding.root)

        adapter = WebAdapter(webs) { web -> mostrarAviso(web) }
        binding.rvWebs.layoutManager = LinearLayoutManager(this)
        binding.rvWebs.adapter = adapter

        swipeParaBorrar()
        binding.fabAniadir.setOnClickListener { dialogoAniadir() }
    }

    // Aviso con la descripcion y el email de administrador de la web
    private fun mostrarAviso(web: Web) {
        AlertDialog.Builder(this)
            .setTitle(web.nombre)
            .setMessage("${web.descripcion}\n\nEmail: ${web.email}")
            .setPositiveButton("Cerrar", null)
            .show()
    }

    // Deslizar hacia la derecha un elemento lo borra de la lista
    private fun swipeParaBorrar() {
        val callback = object : ItemTouchHelper.SimpleCallback(0, ItemTouchHelper.RIGHT) {
            override fun onMove(
                recyclerView: RecyclerView,
                viewHolder: RecyclerView.ViewHolder,
                target: RecyclerView.ViewHolder
            ): Boolean = false

            override fun onSwiped(viewHolder: RecyclerView.ViewHolder, direction: Int) {
                val posicion = viewHolder.bindingAdapterPosition
                if (posicion != RecyclerView.NO_POSITION) {
                    webs.removeAt(posicion)
                    adapter.notifyItemRemoved(posicion)
                }
            }
        }
        ItemTouchHelper(callback).attachToRecyclerView(binding.rvWebs)
    }

    // Dialogo con un cuadro de texto para poner el nombre de la nueva web
    private fun dialogoAniadir() {
        val input = EditText(this)
        AlertDialog.Builder(this)
            .setTitle("Nueva web")
            .setView(input)
            .setPositiveButton("Añadir") { _, _ ->
                val nombre = input.text.toString().trim()
                if (nombre.isNotEmpty()) {
                    webs.add(
                        Web(nombre, "https://www.$nombre.com",
                            "Web añadida por el usuario.",
                            "admin@$nombre.com", iconos[contadorIconos++ % iconos.size])
                    )
                    adapter.notifyItemInserted(webs.size - 1)
                }
            }
            .setNegativeButton("Cancelar", null)
            .show()
    }
}
