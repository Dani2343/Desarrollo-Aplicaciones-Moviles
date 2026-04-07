package com.example.actividad2.Activities.UI.Main

import android.os.Bundle
import android.view.Gravity
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.drawerlayout.widget.DrawerLayout
import androidx.core.view.GravityCompat
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.android.material.navigation.NavigationView
import com.example.actividad2.R
import com.example.actividad2.Activities.UI.Main.Productos.FragmentoSeccionProductos

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val toolbar = findViewById<Toolbar>(R.id.toolbar_main)
        val drawerLayout = findViewById<DrawerLayout>(R.id.Drawer_Layout)
        val navLateral = findViewById<NavigationView>(R.id.Barra_Navegacion)
        val navInferior = findViewById<BottomNavigationView>(R.id.Boton_Navegacion)

        // 1. Cargar las tarjetas SOLO al arrancar (Inicio por defecto)
        if (savedInstanceState == null) {
            mostrarTarjetas()
        }

        toolbar.setNavigationOnClickListener {
            drawerLayout.openDrawer(GravityCompat.START)
        }

        navLateral.setNavigationItemSelectedListener { menuItem ->
            when (menuItem.itemId) {
                R.id.nav_perfil -> Toast.makeText(this, "Perfil", Toast.LENGTH_SHORT).show()
                R.id.nav_ajustes -> Toast.makeText(this, "Ajustes", Toast.LENGTH_SHORT).show()
                R.id.nav_soporte -> Toast.makeText(this, "Soporte", Toast.LENGTH_SHORT).show()
                R.id.nav_salir -> finish()
            }
            drawerLayout.closeDrawers()
            true
        }

        // 2. Controlar la visibilidad en el menú inferior
        navInferior.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.bot_inicio -> {
                    mostrarTarjetas() // Aquí sí las mostramos
                    Toast.makeText(this, "Inicio", Toast.LENGTH_SHORT).show()
                }
                R.id.bot_explorar -> {
                    limpiarPantalla() // Aquí las quitamos
                    Toast.makeText(this, "Explorar", Toast.LENGTH_SHORT).show()
                }
                R.id.bot_notificaciones -> {
                    limpiarPantalla() // Aquí también las quitamos
                    Toast.makeText(this, "Notificaciones", Toast.LENGTH_SHORT).show()
                }
            }
            true
        }
    }

    // Función para mostrar las 4 tarjetas azules
    private fun mostrarTarjetas() {
        supportFragmentManager.beginTransaction()
            .replace(R.id.Fragment_Header, FragmentoSeccionProductos())
            .commit()
    }

    // Función para vaciar el contenedor cuando no estés en Inicio
    private fun limpiarPantalla() {
        val fragmento = supportFragmentManager.findFragmentById(R.id.Fragment_Header)
        if (fragmento != null) {
            supportFragmentManager.beginTransaction()
                .remove(fragmento)
                .commit()
        }
    }
}