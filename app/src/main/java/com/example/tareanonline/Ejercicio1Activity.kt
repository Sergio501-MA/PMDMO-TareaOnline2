package com.example.tareanonline

import android.os.Bundle
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import androidx.core.widget.doAfterTextChanged
import com.example.tareanonline.databinding.ActivityEjercicio1Binding

class Ejercicio1Activity : AppCompatActivity() {

    private lateinit var binding: ActivityEjercicio1Binding
    private var actualizando = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityEjercicio1Binding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.etTasa.setText("1.08")

        binding.etTasa.doAfterTextChanged { convertir(desdeEuros = true) }
        binding.etEuros.doAfterTextChanged { convertir(desdeEuros = true) }
        binding.etDolares.doAfterTextChanged { convertir(desdeEuros = false) }
    }

    // Convierte entre euros y dolares usando la tasa del cuadro de texto
    private fun convertir(desdeEuros: Boolean) {
        if (actualizando) return
        val tasa = binding.etTasa.textoComoNumero() ?: return
        if (tasa <= 0) return

        if (desdeEuros) {
            val euros = binding.etEuros.textoComoNumero() ?: return
            escribir(binding.etDolares, String.format("%.2f", euros * tasa))
        } else {
            val dolares = binding.etDolares.textoComoNumero() ?: return
            escribir(binding.etEuros, String.format("%.2f", dolares / tasa))
        }
    }

    // Escribe el resultado y marca el flag para que no se dispare la conversion al reves
    private fun escribir(campo: EditText, texto: String) {
        actualizando = true
        campo.setText(texto)
        actualizando = false
    }
}

// Devuelve el texto como numero o null si esta vacio o tiene letras (evita el crash)
private fun EditText.textoComoNumero(): Double? {
    val s = text.toString().replace(",", ".").trim()
    return s.toDoubleOrNull()
}
