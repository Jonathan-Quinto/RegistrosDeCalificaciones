package com.jonathanquinto.registrodecalificacion

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import java.io.FileNotFoundException

class HistorialActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_historial)
        val tvHistorial = findViewById<TextView>(R.id.tvHistorial)
        try {
            val texto = openFileInput("historial_calificaciones.txt").bufferedReader().readText()
            tvHistorial.text = if (texto.isBlank()) "No hay registros." else texto
        } catch (e: FileNotFoundException) {
            tvHistorial.text = "No hay historial todavía."
        }
        findViewById<Button>(R.id.btnRegresar).setOnClickListener { finish() }
    }
}
