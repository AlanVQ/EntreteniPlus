package com.example.entreniplus
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.example.entreniplus.databinding.ActivityActualizarResenaBinding
class ActualizarResenaActivity : AppCompatActivity() {
    private lateinit var binding: ActivityActualizarResenaBinding
    private lateinit var db: ResenasDataBaseHelper
    private var idResena: Int = -1
    private var rutaPosterActual: String = ""
    private val seleccionarImagen = registerForActivityResult(
        ActivityResultContracts.GetContent()
    ) { uri ->
        if (uri != null) {
            val nuevaRuta = ImagenHelper.guardarImagenInterna(this, uri)
            if (nuevaRuta.isNotEmpty()) {
                rutaPosterActual = nuevaRuta
                ImagenHelper.cargarImagen(binding.ivPosterPreview, nuevaRuta)
                Toast.makeText(
                    this, R.string.toast_poster_cargado, Toast.LENGTH_SHORT
                ).show()
            } else {
                Toast.makeText(
                    this, R.string.toast_error_poster, Toast.LENGTH_SHORT
                ).show()
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityActualizarResenaBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setSupportActionBar(binding.toolbar)
        db = ResenasDataBaseHelper(this)
        idResena = intent.getIntExtra("id_resena", -1)
        if (idResena == -1) {
            finish()
            return
        }
        val item = db.consultarResenaPorId(idResena)
        binding.etTitulo.setText(item.titulo)
        if (item.tipo == "Serie") {
            binding.rbSerie.isChecked = true
        } else {
            binding.rbPelicula.isChecked = true
        }

        binding.etAnio.setText(item.anio)
        binding.etGenero.setText(item.genero)
        binding.rbCalificacion.rating = item.calificacion
        binding.etResena.setText(item.resena)
        rutaPosterActual = item.rutaPoster
        ImagenHelper.cargarImagen(binding.ivPosterPreview, rutaPosterActual)

        binding.btnElegirPoster.setOnClickListener {
            seleccionarImagen.launch("image/*")
        }

        binding.btnActualizar.setOnClickListener {
            val titulo = binding.etTitulo.text.toString().trim()
            val tipo = if (binding.rbPelicula.isChecked) "Película" else "Serie"
            val anio = binding.etAnio.text.toString().trim()
            val genero = binding.etGenero.text.toString().trim()
            val calif = binding.rbCalificacion.rating
            val resena = binding.etResena.text.toString().trim()
            if (titulo.isEmpty() || anio.isEmpty() ||
                genero.isEmpty() || resena.isEmpty()
            ) {
                AlertDialog.Builder(this)
                    .setTitle(R.string.dialogo_campos_titulo)
                    .setMessage(R.string.dialogo_campos_mensaje)
                    .setPositiveButton(R.string.dialogo_aceptar, null)
                    .show()
            } else {
                val resenaEditada = Resena(
                    idResena, titulo, tipo, anio, genero,
                    calif, resena, rutaPosterActual
                )
                db.actualizarResena(resenaEditada)
                Toast.makeText(
                    applicationContext,
                    R.string.toast_actualizado,
                    Toast.LENGTH_SHORT
                ).show()
                startActivity(Intent(applicationContext,
                    MainActivity::class.java))
                finishAffinity()
            }
        }
    }
}