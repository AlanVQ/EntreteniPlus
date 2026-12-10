package com.example.entreniplus
import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.RatingBar
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.recyclerview.widget.RecyclerView
class AdaptadorResenas(
    private var resenas: List<Resena>,
    private val context: Context
) : RecyclerView.Adapter<AdaptadorResenas.ResenaViewHolder>() {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ResenaViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_resena, parent, false)
        return ResenaViewHolder(view)
    }
    override fun onBindViewHolder(holder: ResenaViewHolder, position: Int) {
        val item = resenas[position]
        holder.itemTitulo.text = item.titulo
        holder.itemTipoAnio.text = "${item.tipo} • ${item.anio}"
        holder.itemGenero.text = item.genero
        holder.itemCalificacion.rating = item.calificacion
        holder.itemResena.text = item.resena

        ImagenHelper.cargarImagen(holder.itemPoster, item.rutaPoster)

        holder.itemView.setOnClickListener {
            val detalle = "Tipo: ${item.tipo}\n" +
                    "Año: ${item.anio}\n" +
                    "Género: ${item.genero}\n" +
                    "Calificación: ${item.calificacion} / 5.0 ★\n\n" +
                    "Reseña:\n${item.resena}"
            AlertDialog.Builder(context)
                .setTitle(item.titulo)
                .setMessage(detalle)
                .setPositiveButton(R.string.dialogo_detalle_cerrar, null)
                .show()
        }


        holder.itemEditar.setOnClickListener {
            val intent = Intent(
                context,
                ActualizarResenaActivity::class.java
            ).apply {
                putExtra("id_resena", item.id)
            }
            context.startActivity(intent)
        }

        holder.itemEliminar.setOnClickListener {
            val pregunta = "¿Seguro que deseas eliminar \"${item.titulo}\"?"
            AlertDialog.Builder(context)
                .setTitle(R.string.dialogo_eliminar_titulo)
                .setMessage(pregunta)
                .setPositiveButton(R.string.dialogo_btn_eliminar) { _, _ ->
                    val db = ResenasDataBaseHelper(context)
                    db.eliminarResena(item.id)
                    ImagenHelper.eliminarImagen(item.rutaPoster)
                    refrescarLista(db.consultarResenas())
                    Toast.makeText(
                        context,
                        R.string.toast_eliminado,
                        Toast.LENGTH_SHORT
                    ).show()
                }
                .setNegativeButton(R.string.dialogo_btn_cancelar, null)
                .show()
        }
    }
    override fun getItemCount(): Int {
        return resenas.size
    }
    class ResenaViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val itemPoster: ImageView = itemView.findViewById(R.id.ivPosterItem)
        val itemTitulo: TextView = itemView.findViewById(R.id.tvTituloItem)
        val itemTipoAnio: TextView = itemView.findViewById(R.id.tvTipoAnioItem)
        val itemGenero: TextView = itemView.findViewById(R.id.tvGeneroItem)
        val itemCalificacion: RatingBar =
            itemView.findViewById(R.id.rbCalificacionItem)
        val itemResena: TextView = itemView.findViewById(R.id.tvResenaItem)
        val itemEditar: ImageView = itemView.findViewById(R.id.ivEditar)
        val itemEliminar: ImageView = itemView.findViewById(R.id.ivEliminar)
    }
    fun refrescarLista(nuevaLista: List<Resena>) {
        resenas = nuevaLista
        notifyDataSetChanged()
    }
}