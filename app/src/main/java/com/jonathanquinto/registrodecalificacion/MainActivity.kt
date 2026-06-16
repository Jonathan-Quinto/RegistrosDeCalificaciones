package com.jonathanquinto.registrodecalificacion

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    private lateinit var tvNombre: TextView
    private lateinit var tvCarrera: TextView
    private lateinit var ivEstudiante: ImageView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        tvNombre = findViewById(R.id.tvNombre)
        tvCarrera = findViewById(R.id.tvCarrera)
        ivEstudiante = findViewById(R.id.ivEstudiante)
        findViewById<Button>(R.id.btnConfigurar).setOnClickListener {
            startActivity(Intent(this, ConfiguracionActivity::class.java))
        }
        findViewById<Button>(R.id.btnRegistrar).setOnClickListener {
            startActivity(Intent(this, RegistroCalificacionActivity::class.java))
        }
        findViewById<Button>(R.id.btnHistorial).setOnClickListener {
            startActivity(Intent(this, HistorialActivity::class.java))
        }
        findViewById<Button>(R.id.btnSalir).setOnClickListener { finish() }
    }

    override fun onResume() {
        super.onResume()
        val prefs = getSharedPreferences("estudiante_prefs", Context.MODE_PRIVATE)
        val nombre = prefs.getString("nombre", null)
        val carrera = prefs.getString("carrera", "No configurada")
        
        tvNombre.text = "Estudiante: " + (nombre ?: "No configurado")
        tvCarrera.text = "Carrera: " + carrera
        
        // Mostrar imagen solo si hay un nombre configurado
        if (nombre != null) {
            ivEstudiante.setImageResource(R.drawable.mi_foto)
            ivEstudiante.visibility = android.view.View.VISIBLE
        } else {
            ivEstudiante.visibility = android.view.View.GONE
        }
    }
}
