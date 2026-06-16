package com.jonathanquinto.registrodecalificacion

import android.graphics.Color
import android.graphics.Typeface
import android.os.Bundle
import android.view.Gravity
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import java.io.FileNotFoundException

class HistorialActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_historial)

        val container = findViewById<LinearLayout>(R.id.llHistorialContainer)
        val tvEmpty = findViewById<TextView>(R.id.tvEmptyState)

        try {
            val content = openFileInput("historial_calificaciones.txt").bufferedReader().readText()
            val blocks = content.split("-----------------------------")
                .filter { it.trim().isNotEmpty() }
                .reversed() // Mostrar más recientes primero

            if (blocks.isEmpty()) {
                tvEmpty.text = "No hay registros."
            } else {
                tvEmpty.visibility = android.view.View.GONE
                for (block in blocks) {
                    val card = crearCardRegistro(block.trim())
                    container.addView(card)
                }
            }
        } catch (e: FileNotFoundException) {
            tvEmpty.text = "No hay historial todavía."
        }

        findViewById<Button>(R.id.btnRegresar).setOnClickListener { finish() }
    }

    private fun crearCardRegistro(texto: String): CardView {
        val card = CardView(this)
        val cardParams = LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        )
        cardParams.setMargins(0, 0, 0, 32)
        card.layoutParams = cardParams
        card.radius = 24f
        card.cardElevation = 8f
        card.useCompatPadding = true

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.setPadding(40, 40, 40, 40)

        val lines = texto.lines()
        var asignatura = ""; var notas = ""; var promedio = ""; var condicion = ""; var fecha = ""
        
        // Extraer datos
        val notaList = mutableListOf<String>()
        for (line in lines) {
            when {
                line.startsWith("Asignatura: ") -> asignatura = line.substringAfter(": ")
                line.startsWith("Nota") && line.contains(":") -> notaList.add(line.substringAfter(": "))
                line.startsWith("Promedio: ") -> promedio = line.substringAfter(": ")
                line.startsWith("Condición: ") -> condicion = line.substringAfter(": ")
                line.startsWith("Fecha: ") -> fecha = line.substringAfter(": ")
            }
        }
        notas = notaList.joinToString(", ")

        // Si no hay condición en el archivo, calcular una básica
        if (condicion.isEmpty() && promedio.isNotEmpty()) {
            val promNum = promedio.replace(",", ".").toDoubleOrNull() ?: 0.0
            condicion = when {
                promNum >= 90 -> "Excelente"
                promNum >= 70 -> "Bueno"
                else -> "Fallido"
            }
        }

        // Estilo basado en condición
        val (bgColor, textColor) = when (condicion) {
            "Excelente" -> "#E8F5E9" to "#2E7D32"
            "Bueno", "Mínimo aprobado" -> "#E3F2FD" to "#1565C0"
            "Regular" -> "#FFF9C4" to "#F9A825"
            else -> "#FFEBEE" to "#C62828"
        }
        card.setCardBackgroundColor(Color.parseColor(bgColor))

        // Añadir vistas
        layout.addView(createTextView("Asignatura: $asignatura", 17f, true, Color.BLACK))
        layout.addView(createTextView("Notas: $notas", 15f, false, Color.DKGRAY))
        
        val row = LinearLayout(this)
        row.orientation = LinearLayout.HORIZONTAL
        row.addView(createTextView("Promedio: $promedio", 15f, true, Color.BLACK, 1f))
        
        val tvCond = createTextView(condicion, 15f, true, Color.parseColor(textColor))
        tvCond.gravity = Gravity.END
        row.addView(tvCond)
        
        layout.addView(row)
        layout.addView(createTextView("Fecha: $fecha", 13f, false, Color.GRAY))

        card.addView(layout)
        return card
    }

    private fun createTextView(text: String, size: Float, bold: Boolean, color: Int, weight: Float = 0f): TextView {
        val tv = TextView(this)
        tv.text = text
        tv.textSize = size
        tv.setTextColor(color)
        if (bold) tv.setTypeface(null, Typeface.BOLD)
        if (weight > 0) {
            tv.layoutParams = LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, weight)
        } else {
            val params = LinearLayout.LayoutParams(LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT)
            params.setMargins(0, 4, 0, 4)
            tv.layoutParams = params
        }
        return tv
    }
}
