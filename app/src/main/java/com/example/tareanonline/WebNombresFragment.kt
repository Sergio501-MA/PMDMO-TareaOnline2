package com.example.tareanonline

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.tareanonline.databinding.FragmentWebNombresBinding
import com.example.tareanonline.databinding.ItemWebNombreBinding

// Fragment 1: lista con los nombres de las webs
class WebNombresFragment : Fragment() {

    // La actividad que use este fragment debe implementar esta interfaz
    interface OnWebSeleccionadaListener {
        fun onWebSeleccionada(web: Web)
    }

    private var listener: OnWebSeleccionadaListener? = null
    private var _binding: FragmentWebNombresBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentWebNombresBinding.inflate(inflater, container, false)
        listener = activity as? OnWebSeleccionadaListener
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val webs = requireArguments().getSerializable("webs") as ArrayList<Web>
        binding.rvNombres.layoutManager = LinearLayoutManager(requireContext())
        binding.rvNombres.adapter = NombreAdapter(webs) { web ->
            listener?.onWebSeleccionada(web)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    companion object {
        fun newInstance(webs: List<Web>): WebNombresFragment {
            val fragment = WebNombresFragment()
            fragment.arguments = Bundle().apply {
                putSerializable("webs", ArrayList(webs))
            }
            return fragment
        }
    }
}

// Adapter minimo: solo muestra el nombre de cada web
class NombreAdapter(
    private val webs: List<Web>,
    private val onClick: (Web) -> Unit
) : RecyclerView.Adapter<NombreAdapter.Holder>() {

    class Holder(val binding: ItemWebNombreBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): Holder {
        val binding = ItemWebNombreBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return Holder(binding)
    }

    override fun getItemCount(): Int = webs.size

    override fun onBindViewHolder(holder: Holder, position: Int) {
        holder.binding.tvNombreWeb.text = webs[position].nombre
        holder.binding.root.setOnClickListener { onClick(webs[position]) }
    }
}
