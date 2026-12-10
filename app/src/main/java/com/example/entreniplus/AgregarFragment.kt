package com.example.entreniplus

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.Fragment
import com.example.entreniplus.databinding.FragmentAgregarBinding

class AgregarFragment : Fragment() {

    private lateinit var binding: FragmentAgregarBinding
    private lateinit var db: ResenasDataBaseHelper
    private var rutaPosterSeleccionado: String = ""

    private val seleccionarImagen = registerForActivityResult(
        ActivityResultContracts.GetContent()
    ) { uri ->
        if (uri != null) {
            val nuevaRuta = ImagenHelper.guardarImagenInterna(requireContext(), uri)
            if (nuevaRuta.isNotEmpty()) {
                ImagenHelper.eliminarImagen(rutaPosterSeleccionado)
                rutaPosterSeleccionado = nuevaRuta
                ImagenHelper.cargarImagen(binding.ivPosterPreview, rutaPosterSeleccionado)
                Toast.makeText(
                    requireContext(),
                    R.string.toast_poster_cargado,
                    Toast.LENGTH_SHORT
                ).show()
            } else {
                Toast.makeText(
                    requireContext(),
                    R.string.toast_error_poster,
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentAgregarBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        db = ResenasDataBaseHelper(requireContext())

        binding.btnElegirPoster.setOnClickListener {
            seleccionarImagen.launch("image/*")
        }

        binding.btnGuardar.setOnClickListener {
            val titulo = binding.etTitulo.text.toString().trim()
            val tipo = if (binding.rbPelicula.isChecked) {
                getString(R.string.opcion_pelicula)
            } else {
                getString(R.string.opcion_serie)
            }
            val anio = binding.etAnio.text.toString().trim()
            val genero = binding.etGenero.text.toString().trim()
            val calificacion = binding.rbCalificacion.rating
            val resena = binding.etResena.text.toString().trim()

            if (titulo.isEmpty() || anio.isEmpty() || genero.isEmpty() || resena.isEmpty()) {
                AlertDialog.Builder(requireContext())
                    .setTitle(R.string.dialogo_campos_titulo)
                    .setMessage(R.string.dialogo_campos_mensaje)
                    .setPositiveButton(R.string.dialogo_aceptar, null)
                    .show()
                return@setOnClickListener
            }

            val nuevaResena = Resena(
                id = 0,
                titulo = titulo,
                tipo = tipo,
                anio = anio,
                genero = genero,
                calificacion = calificacion,
                resena = resena,
                rutaPoster = rutaPosterSeleccionado
            )

            db.guardarResena(nuevaResena)
            Toast.makeText(requireContext(), R.string.toast_guardado, Toast.LENGTH_SHORT).show()

            (activity as MainActivity).irAInicio()
        }
    }
}