package com.tuequipo.coronelburgos_c1

import android.os.Bundle
import android.view.animation.AnimationUtils
import android.widget.Button
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.enableEdgeToEdge
import android.view.View

class ConfigActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_config)

        val btnSalirConfig = findViewById<Button>(R.id.btnSalirConfig)
        val ovalo = findViewById<View>(R.id.ovaloAnimado)


        val anim = AnimationUtils.loadAnimation(this, R.anim.mover_ovalo)
        ovalo.startAnimation(anim)

        btnSalirConfig.setOnClickListener {
            finish()
        }

        Toast.makeText(this, "¡Bienvenido a la pantalla de Configuración!", Toast.LENGTH_SHORT).show()
    }
}
