package com.example.tareanonline

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.tareanonline.databinding.ActivityEjercicio3Binding

class Ejercicio3Activity : AppCompatActivity(), WebNombresFragment.OnWebSeleccionadaListener {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val binding = ActivityEjercicio3Binding.inflate(layoutInflater)
        setContentView(binding.root)

        if (savedInstanceState == null) {
            supportFragmentManager.beginTransaction()
                .replace(R.id.contenedorNombres, WebNombresFragment.newInstance(DatosWebs.webs))
                .replace(R.id.contenedorDetalle, DetalleWebFragment())
                .commit()
        }
    }

    // El fragment 1 avisa de la web pulsada y yo se la paso al fragment 2
    override fun onWebSeleccionada(web: Web) {
        val detalle = supportFragmentManager.findFragmentById(R.id.contenedorDetalle)
                as? DetalleWebFragment
        detalle?.mostrar(web)
    }
}
