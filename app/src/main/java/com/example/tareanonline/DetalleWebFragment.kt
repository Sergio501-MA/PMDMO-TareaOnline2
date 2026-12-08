package com.example.tareanonline

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.tareanonline.databinding.FragmentDetalleWebBinding

// Fragment 2: muestra todos los datos de la web seleccionada
class DetalleWebFragment : Fragment() {

    private var _binding: FragmentDetalleWebBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentDetalleWebBinding.inflate(inflater, container, false)
        return binding.root
    }

    // La actividad llama aqui cuando el usuario pulsa una web en el fragment 1
    fun mostrar(web: Web) {
        binding.tvNombre.text = web.nombre
        binding.tvEnlace.text = web.enlace
        binding.tvDescripcion.text = web.descripcion
        binding.tvEmail.text = "Email: ${web.email}"
        binding.ivFoto.setImageResource(web.icono)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
