package com.tuequipo.coronelburgos_c1

import android.Manifest
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.enableEdgeToEdge

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.pm.PackageManager
import android.os.Build
import androidx.core.app.ActivityCompat
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat


class SegundaClase : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.segunda_pantalla)

        val nombre = intent.getStringExtra("nombre")
        val cargo = intent.getStringExtra("cargo")
        val edad = intent.getStringExtra("edad")
        val txtResultado = findViewById<TextView>(R.id.txtResultado)
        val btnBuscar = findViewById<Button>(R.id.btnBuscarGoogle)
        val btnRegresarMenu = findViewById<Button>(R.id.btnRegresarMenu)
        val btnEnviarReporte = findViewById<Button>(R.id.btnEnviarReporte)

        Toast.makeText(this, "Perfil del trabajador", Toast.LENGTH_SHORT).show()

        txtResultado.text = "Nombre: $nombre\nCargo: $cargo\nEdad: $edad años"

        btnBuscar.setOnClickListener {
            val url = "https://www.google.com/search?q=$nombre"
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
            startActivity(intent)
        }

        btnEnviarReporte.setOnClickListener {
            val channelId = "reporte_channel"

            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                val channel = NotificationChannel(
                    channelId,
                    "Canal de Reportes",
                    NotificationManager.IMPORTANCE_DEFAULT
                )
                val manager = getSystemService(NotificationManager::class.java)
                manager.createNotificationChannel(channel)
            }

            val notification = NotificationCompat.Builder(this, channelId)
                .setSmallIcon(android.R.drawable.ic_dialog_info)
                .setContentTitle("Reporte enviado")
                .setContentText("El reporte del perfil fue enviado correctamente.")
                .setPriority(NotificationCompat.PRIORITY_DEFAULT)
                .build()

            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                requestPermissions(arrayOf(android.Manifest.permission.POST_NOTIFICATIONS), 1)
            }

            if (ActivityCompat.checkSelfPermission(
                    this,
                    Manifest.permission.POST_NOTIFICATIONS
                ) != PackageManager.PERMISSION_GRANTED
            ) {
                // TODO: Consider calling
                //    ActivityCompat#requestPermissions
                // here to request the missing permissions, and then overriding
                //   public void onRequestPermissionsResult(int requestCode, String[] permissions,
                //                                          int[] grantResults)
                // to handle the case where the user grants the permission. See the documentation
                // for ActivityCompat#requestPermissions for more details.
                return@setOnClickListener
            }
            NotificationManagerCompat.from(this).notify(1, notification)
        }


        btnRegresarMenu.setOnClickListener {
            finish()
        }
    }
}
