package com.jonathanquinto.registrodecalificacion

import android.content.Context
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import java.io.FileNotFoundException
import java.text.SimpleDateFormat
import java.util.*

class RegistroCalificacionActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_registro_calificacion)

        val etAsignatura = findViewById<EditText>(R.id.etAsignatura)
        val etNota1 = findViewById<EditText>(R.id.etNota1)
        val etNota2 = findViewById<EditText>(R.id.etNota2)
        val etNota3 = findViewById<EditText>(R.id.etNota3)
        val etNota4 = findViewById<EditText>(R.id.etNota4)
        val tvPromedio = findViewById<TextView>(R.id.tvPromedio)
        val tvCondicion = findViewById<TextView>(R.id.tvCondicion)

        findViewById<Button>(R.id.btnGuardar).setOnClickListener {
            val asignatura = etAsignatura.text.toString().trim()
            val campos = listOf(etNota1, etNota2, etNota3, etNota4).map { it.text.toString().trim() }
            if (asignatura.isEmpty() || campos.any { it.isEmpty() }) {
                Toast.makeText(this, "Completa todos los campos", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            val notas = campos.map { it.toDoubleOrNull() }
            if (notas.any { it == null || it < 0 || it > 100 }) {
                Toast.makeText(this, "Las notas deben estar entre 0 y 100", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            val promedio = notas.sumOf { it!! } / 4
            val condicion = when {
                promedio >= 91 -> "Excelente"
                promedio >= 81 -> "Bueno"
                promedio >= 71 -> "Regular"
                promedio >= 61 -> "Mínimo aprobado"
                else -> "Reprobado"
            }
            tvPromedio.text = "%.2f".format(promedio)
            tvCondicion.text = condicion

            val prefs = getSharedPreferences("estudiante_prefs", Context.MODE_PRIVATE)
            val fecha = SimpleDateFormat("dd/MM/yyyy hh:mm a", Locale.getDefault()).format(Date())
            val registro = "Estudiante: " + prefs.getString("nombre","N/A") + "\n" +
                "Carrera: " + prefs.getString("carrera","N/A") + "\n" +
                "Grupo: " + prefs.getString("grupo","N/A") + "\n" +
                "Asignatura: " + asignatura + "\n" +
                "Nota 1: " + notas[0] + "\n" +
                "Nota 2: " + notas[1] + "\n" +
                "Nota 3: " + notas[2] + "\n" +
                "Nota 4: " + notas[3] + "\n" +
                "Promedio: " + "%.2f".format(promedio) + "\n" +
                "Condición: " + condicion + "\n" +
                "Fecha: " + fecha + "\n" +
                "-----------------------------\n"
            openFileOutput("historial_calificaciones.txt", Context.MODE_APPEND).use { it.write(registro.toByteArray()) }
            Toast.makeText(this, "Calificación guardada", Toast.LENGTH_SHORT).show()
        }

        findViewById<Button>(R.id.btnLimpiar).setOnClickListener {
            etAsignatura.text.clear()
            listOf(etNota1,etNota2,etNota3,etNota4).forEach { it.text.clear() }
            tvPromedio.text = "-"; tvCondicion.text = "-"
        }
        findViewById<Button>(R.id.btnRegresar).setOnClickListener { finish() }
    }
}
