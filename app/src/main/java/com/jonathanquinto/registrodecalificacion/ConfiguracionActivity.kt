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
        findViewById<Button>(R.id.btnBorrarTodo).setOnClickListener {
            androidx.appcompat.app.AlertDialog.Builder(this)
                .setTitle("¿Borrar todos los datos?")
                .setMessage("Se eliminarán los datos del estudiante y TODO el historial de calificaciones. Esta acción no se puede deshacer.")
                .setPositiveButton("Sí, borrar todo") { _, _ ->
                    // Borrar SharedPreferences
                    prefs.edit().clear().apply()
                    // Borrar Archivo de Historial
                    deleteFile("historial_calificaciones.txt")
                    
                    // Limpiar UI
                    etNombre.text.clear(); etCarrera.text.clear(); etGrupo.text.clear()
                    swNotif.isChecked = false
                    
                    Toast.makeText(this, "Todo ha sido eliminado", Toast.LENGTH_LONG).show()
                }
                .setNegativeButton("Cancelar", null)
                .show()
        }
        findViewById<Button>(R.id.btnRegresar).setOnClickListener { finish() }
    }
}
