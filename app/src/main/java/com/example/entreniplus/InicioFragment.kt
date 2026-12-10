package com.example.entreniplus

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.entreniplus.databinding.FragmentInicioBinding

class InicioFragment : Fragment() {

    private lateinit var binding: FragmentInicioBinding
    private lateinit var db: ResenasDataBaseHelper
    private lateinit var adaptadorResenas: AdaptadorResenas

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentInicioBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        db = ResenasDataBaseHelper(requireContext())
        val lista = db.consultarResenas()

        adaptadorResenas = AdaptadorResenas(lista, requireContext())
        binding.rvResenas.layoutManager = LinearLayoutManager(requireContext())
        binding.rvResenas.adapter = adaptadorResenas

        binding.fbAgregar.setOnClickListener {
            (activity as MainActivity).irAAgregar()
        }
    }

    override fun onResume() {
        super.onResume()
        val lista = db.consultarResenas()
        adaptadorResenas.refrescarLista(lista)
    }
}