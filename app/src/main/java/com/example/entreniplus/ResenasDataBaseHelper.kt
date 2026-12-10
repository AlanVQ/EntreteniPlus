package com.example.entreniplus
import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
class ResenasDataBaseHelper(context: Context) : SQLiteOpenHelper(
    context,
    NOMBRE_BD,
    null,
    VERSION_BD
) {
    companion object {
        private const val NOMBRE_BD = "entreniplus.db"
        private const val VERSION_BD = 1
    }
    override fun onCreate(db: SQLiteDatabase?) {
        val crearTabla = "CREATE TABLE resenas(" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "titulo TEXT, tipo TEXT, anio TEXT, " +
                "genero TEXT, calificacion REAL, " +
                "resena TEXT, ruta_poster TEXT)"
        db?.execSQL(crearTabla)
    }
    override fun onUpgrade(
        db: SQLiteDatabase?,
        oldVersion: Int,
        newVersion: Int
    ) {
        val dropTable = "DROP TABLE IF EXISTS resenas"
        db?.execSQL(dropTable)
        onCreate(db)
    }
    fun guardarResena(item: Resena) {
        val db = writableDatabase
        val valores = ContentValues().apply {
            put("titulo", item.titulo)
            put("tipo", item.tipo)
            put("anio", item.anio)
            put("genero", item.genero)
            put("calificacion", item.calificacion)
            put("resena", item.resena)
            put("ruta_poster", item.rutaPoster)
        }
        db.insert("resenas", null, valores)
        db.close()
    }

    fun consultarResenas(): List<Resena> {
        val listaResenas = mutableListOf<Resena>()
        val db = readableDatabase
        val consulta = "SELECT * FROM resenas ORDER BY id DESC"
        val cursor = db.rawQuery(consulta, null)
        while (cursor.moveToNext()) {
            val id = cursor.getInt(cursor.getColumnIndexOrThrow("id"))
            val titulo = cursor.getString(cursor.getColumnIndexOrThrow("titulo"))
            val tipo = cursor.getString(cursor.getColumnIndexOrThrow("tipo"))
            val anio = cursor.getString(cursor.getColumnIndexOrThrow("anio"))
            val genero = cursor.getString(cursor.getColumnIndexOrThrow("genero"))
            val calif =
                cursor.getFloat(cursor.getColumnIndexOrThrow("calificacion"))
            val resena = cursor.getString(cursor.getColumnIndexOrThrow("resena"))
            val poster =
                cursor.getString(cursor.getColumnIndexOrThrow("ruta_poster"))
            val item = Resena(id, titulo, tipo, anio, genero, calif, resena,
                poster)
            listaResenas.add(item)
        }
        cursor.close()
        db.close()
        return listaResenas
    }
    fun consultarResenaPorId(idResena: Int): Resena {
        val db = readableDatabase
        val consulta = "SELECT * FROM resenas WHERE id=$idResena"
        val cursor = db.rawQuery(consulta, null)
        cursor.moveToFirst()
        val id = cursor.getInt(cursor.getColumnIndexOrThrow("id"))
        val titulo = cursor.getString(cursor.getColumnIndexOrThrow("titulo"))
        val tipo = cursor.getString(cursor.getColumnIndexOrThrow("tipo"))
        val anio = cursor.getString(cursor.getColumnIndexOrThrow("anio"))
        val genero = cursor.getString(cursor.getColumnIndexOrThrow("genero"))
        val calif = cursor.getFloat(cursor.getColumnIndexOrThrow("calificacion"))
        val resena = cursor.getString(cursor.getColumnIndexOrThrow("resena"))
        val poster = cursor.getString(cursor.getColumnIndexOrThrow("ruta_poster"))
        cursor.close()
        db.close()
        return Resena(id, titulo, tipo, anio, genero, calif, resena, poster)
    }

    fun actualizarResena(item: Resena) {
        val db = writableDatabase
        val valores = ContentValues().apply {
            put("titulo", item.titulo)
            put("tipo", item.tipo)
            put("anio", item.anio)
            put("genero", item.genero)
            put("calificacion", item.calificacion)
            put("resena", item.resena)
            put("ruta_poster", item.rutaPoster)
        }
        db.update("resenas", valores, "id=?", arrayOf(item.id.toString()))
        db.close()
    }
    fun eliminarResena(idResena: Int) {
        val db = writableDatabase
        db.delete("resenas", "id=?", arrayOf(idResena.toString()))
        db.close()
    }
}

