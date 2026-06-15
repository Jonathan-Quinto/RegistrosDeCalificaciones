package com.jonathanquinto.registrodecalificacion

import android.content.Context
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class ConfiguracionActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_configuracion)

        val etNombre = findViewById<EditText>(R.id.etNombre)
        val etCarrera = findViewById<EditText>(R.id.etCarrera)
        val etGrupo = findViewById<EditText>(R.id.etGrupo)
        val swNotif = findViewById<Switch>(R.id.swNotificaciones)

        val prefs = getSharedPreferences("estudiante_prefs", Context.MODE_PRIVATE)
        etNombre.setText(prefs.getString("nombre", ""))
        etCarrera.setText(prefs.getString("carrera", ""))
        etGrupo.setText(prefs.getString("grupo", ""))
        swNotif.isChecked = prefs.getBoolean("notificaciones", false)

        findViewById<Button>(R.id.btnGuardar).setOnClickListener {
            val nombre = etNombre.text.toString().trim()
            val carrera = etCarrera.text.toString().trim()
            val grupo = etGrupo.text.toString().trim()
            if (nombre.isEmpty() || carrera.isEmpty() || grupo.isEmpty()) {
                Toast.makeText(this, "Completa todos los campos", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            prefs.edit().putString("nombre", nombre).putString("carrera", carrera)
                .putString("grupo", grupo).putBoolean("notificaciones", swNotif.isChecked).apply()
            Toast.makeText(this, "Datos guardados", Toast.LENGTH_SHORT).show()
            finish()
        }
        findViewById<Button>(R.id.btnLimpiar).setOnClickListener {
            etNombre.text.clear(); etCarrera.text.clear(); etGrupo.text.clear()
            swNotif.isChecked = false
        }
        findViewById<Button>(R.id.btnRegresar).setOnClickListener { finish() }
    }
}
