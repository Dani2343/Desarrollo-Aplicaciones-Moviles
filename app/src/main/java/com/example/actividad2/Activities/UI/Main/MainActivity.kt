package com.example.actividad2.Activities.UI.Main

import android.os.Bundle
import android.view.Gravity
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.drawerlayout.widget.DrawerLayout
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.android.material.navigation.NavigationView
import com.example.actividad2.R

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // 1. Vincular los componentes del XML
        val toolbar = findViewById<Toolbar>(R.id.toolbar_main)
        val drawerLayout = findViewById<DrawerLayout>(R.id.Drawer_Layout)
        val navLateral = findViewById<NavigationView>(R.id.Barra_Navegacion)
        val navInferior = findViewById<BottomNavigationView>(R.id.Boton_Navegacion)

        // 2. Configurar el clic en las 3 rayitas (Menú Hamburguesa)
        toolbar.setNavigationOnClickListener {
            // Usamos START para que sea compatible con todos los idiomas
            drawerLayout.openDrawer(Gravity.LEFT)
        }

        // 3. Acciones del Menú Lateral (Las 4 opciones: Perfil, Ajustes, Soporte, Salir)
        navLateral.setNavigationItemSelectedListener { menuItem ->
            when (menuItem.itemId) {
                R.id.nav_perfil -> {
                    Toast.makeText(this, "Abriendo Mi Perfil", Toast.LENGTH_SHORT).show()
                }
                R.id.nav_ajustes -> {
                    Toast.makeText(this, "Abriendo Configuración", Toast.LENGTH_SHORT).show()
                }
                R.id.nav_soporte -> {
                    Toast.makeText(this, "Contactando a Soporte Técnico", Toast.LENGTH_SHORT).show()
                }
                R.id.nav_salir -> {
                    // Cierra la actividad actual y regresa al Login
                    finish()
                }
            }
            // Cerramos el panel lateral después de hacer clic
            drawerLayout.closeDrawers()
            true
        }

        // 4. Acciones del Menú Inferior (Footer - 3 opciones)
        navInferior.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.bot_inicio -> {
                    Toast.makeText(this, "Inicio", Toast.LENGTH_SHORT).show()
                }
                R.id.bot_explorar -> {
                    Toast.makeText(this, "Explorar", Toast.LENGTH_SHORT).show()
                }
                R.id.bot_notificaciones -> {
                    Toast.makeText(this, "Notificaciones", Toast.LENGTH_SHORT).show()
                }
            }
            true
        }
    }
}