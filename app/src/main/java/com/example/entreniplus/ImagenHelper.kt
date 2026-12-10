package com.example.entreniplus
import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.net.Uri
import android.widget.ImageView
import java.io.File
import java.io.FileOutputStream
object ImagenHelper {

    fun guardarImagenInterna(context: Context, uri: Uri): String {
        return try {
            val input = context.contentResolver.openInputStream(uri) ?: return ""
            val bitmap = BitmapFactory.decodeStream(input)
            input.close()
            if (bitmap == null) return ""
            val nombre = "poster_${System.currentTimeMillis()}.jpg"
            val archivo = File(context.filesDir, nombre)
            val output = FileOutputStream(archivo)
            bitmap.compress(Bitmap.CompressFormat.JPEG, 80, output)
            output.flush()
            output.close()
            archivo.absolutePath
        } catch (e: Exception) {
            ""
        }
    }


    fun cargarImagen(imageView: ImageView, ruta: String) {
        if (ruta.isNotEmpty()) {
            val archivo = File(ruta)
            if (archivo.exists()) {
                val bitmap = BitmapFactory.decodeFile(archivo.absolutePath)
                if (bitmap != null) {
                    imageView.setImageBitmap(bitmap)
                    return
                }
            }
        }
        imageView.setImageResource(R.drawable.ic_poster_default)
    }


    fun eliminarImagen(ruta: String) {
        if (ruta.isNotEmpty()) {
            val archivo = File(ruta)
            if (archivo.exists()) {
                archivo.delete()
            }
        }
    }
}

