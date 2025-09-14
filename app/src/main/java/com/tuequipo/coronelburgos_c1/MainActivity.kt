package com.tuequipo.coronelburgos_c1

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Switch
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import android.graphics.Color
import android.widget.LinearLayout
import android.widget.TextView
import android.view.Menu
import android.view.MenuItem
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.appcompat.app.ActionBarDrawerToggle
import androidx.drawerlayout.widget.DrawerLayout
import com.google.android.material.navigation.NavigationView

class MainActivity : AppCompatActivity() {

    private lateinit var drawerLayout: DrawerLayout
    private lateinit var toggle: ActionBarDrawerToggle

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val txtNombre = findViewById<EditText>(R.id.txtNombre)
        val txtCargo = findViewById<EditText>(R.id.txtCargo)
        val txtEdad = findViewById<EditText>(R.id.txtEdad)
        val btnMostrar = findViewById<Button>(R.id.btnMonstrar)
        val btnToast = findViewById<Button>(R.id.btnToast)
        val switchTema = findViewById<Switch>(R.id.switchTema)
        val titulo = findViewById<TextView>(R.id.textView)
        val layout = findViewById<LinearLayout>(R.id.mainLayout)

        val toolbar = findViewById<Toolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)

        drawerLayout = findViewById(R.id.drawer_layout)
        val navView = findViewById<NavigationView>(R.id.nav_view)

        toggle = ActionBarDrawerToggle(this, drawerLayout, toolbar, R.string.drawer_open, R.string.drawer_close)
        drawerLayout.addDrawerListener(toggle)
        toggle.syncState()

        btnToast.setOnClickListener {
            val nombre = txtNombre.text.toString()
            val cargo = txtCargo.text.toString()
            val edad = txtEdad.text.toString()

            val mensaje = "Hola $nombre, con: $cargo y tienes $edad años."
            Toast.makeText(this, mensaje, Toast.LENGTH_LONG).show()
        }

        btnMostrar.setOnClickListener {
            val nombre = txtNombre.text.toString()
            val cargo = txtCargo.text.toString()
            val edad = txtEdad.text.toString()

            val intent = Intent(this, SegundaClase::class.java)
            intent.putExtra("nombre", nombre)
            intent.putExtra("cargo", cargo)
            intent.putExtra("edad", edad)
            startActivity(intent)
        }

        switchTema.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                layout.setBackgroundColor(Color.parseColor("#282A36"))
                titulo.setTextColor(Color.WHITE)
                switchTema.setTextColor(Color.WHITE)
            } else {
                layout.setBackgroundColor(Color.parseColor("#A5D5E5"))
                titulo.setTextColor(Color.parseColor("#0D47A1"))
                switchTema.setTextColor(Color.parseColor("#0D47A1"))
            }
        }

        navView.setNavigationItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_inicio -> {
                    val intent = Intent(this, InicioActivity::class.java)
                    startActivity(intent)
                }
                R.id.nav_perfil -> {
                    val nombre = findViewById<EditText>(R.id.txtNombre).text.toString()
                    val cargo = findViewById<EditText>(R.id.txtCargo).text.toString()
                    val edad = findViewById<EditText>(R.id.txtEdad).text.toString()

                    val intent = Intent(this, SegundaClase::class.java)
                    intent.putExtra("nombre", nombre)
                    intent.putExtra("cargo", cargo)
                    intent.putExtra("edad", edad)
                    startActivity(intent)
                }
                R.id.nav_configuracion -> {
                    val intent = Intent(this, ConfigActivity::class.java)
                    startActivity(intent)
                }
            }
            drawerLayout.closeDrawers()
            true
        }


    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.menu_main, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        when (item.itemId) {
            R.id.menu_ayuda -> {
                return true
            }
            R.id.menu_cerrar -> {
                return true
            }
        }
        return super.onOptionsItemSelected(item)
    }
}
