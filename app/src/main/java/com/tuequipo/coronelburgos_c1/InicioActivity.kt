package com.tuequipo.coronelburgos_c1

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.enableEdgeToEdge

class InicioActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_inicio)

        val btnVolverMenu = findViewById<Button>(R.id.btnVolverMenu)
        val btnToggleGrafico = findViewById<Button>(R.id.btnToggleGrafico)
        val barraRendimiento = findViewById<View>(R.id.barraRendimiento)

        btnVolverMenu.setOnClickListener {
            finish()
        }

        btnToggleGrafico.setOnClickListener {
            if (barraRendimiento.visibility == View.VISIBLE) {
                barraRendimiento.visibility = View.GONE
                btnToggleGrafico.text = "Mostrar gráfico"
            } else {
                barraRendimiento.visibility = View.VISIBLE
                btnToggleGrafico.text = "Ocultar gráfico"
            }
        }

        Toast.makeText(this, "¡Bienvenido a la pantalla de Inicio!", Toast.LENGTH_SHORT).show()
    }
}
