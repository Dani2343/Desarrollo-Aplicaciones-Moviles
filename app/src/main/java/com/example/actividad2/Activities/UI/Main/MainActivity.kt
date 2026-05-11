package com.example.actividad2.Activities.UI.Main

import android.os.Bundle
import android.widget.Toast
import androidx.activity.OnBackPressedCallback
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.drawerlayout.widget.DrawerLayout
import androidx.core.view.GravityCompat
import androidx.lifecycle.lifecycleScope
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.android.material.navigation.NavigationView
import com.example.actividad2.R
import com.example.actividad2.Activities.UI.Main.Productos.FragmentoSeccionProductos
import com.example.actividad2.Activities.UI.Data.UsuarioRepository
// --- IMPORTANTE: Verifica que esta ruta sea la correcta en tu proyecto ---
import com.example.actividad2.Activities.UI.Main.Perfil.PerfilFragment
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    // Variable para guardar el rol y usarlo en los clics
    private var rolUsuario: String = "cliente"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Inicialización de vistas
        val toolbar = findViewById<Toolbar>(R.id.toolbar_main)
        val drawerLayout = findViewById<DrawerLayout>(R.id.Drawer_Layout)
        val navLateral = findViewById<NavigationView>(R.id.Barra_Navegacion)
        val navInferior = findViewById<BottomNavigationView>(R.id.Boton_Navegacion)

        // --- 1. LÓGICA DE ROLES (SUPABASE) ---
        lifecycleScope.launch {
            rolUsuario = UsuarioRepository.obtenerRolActual()
            actualizarMenusSegunRol(rolUsuario, navLateral, navInferior)
        }

        // --- 2. CONFIGURACIÓN DE INICIO ---
        if (savedInstanceState == null) {
            mostrarTarjetas()
        }

        // Configurar el icono de hamburguesa para abrir el menú
        toolbar.setNavigationOnClickListener {
            drawerLayout.openDrawer(GravityCompat.START)
        }

        // --- 3. NUEVO MANEJO DEL BOTÓN ATRÁS (Dispatcher) ---
        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                if (drawerLayout.isDrawerOpen(GravityCompat.START)) {
                    drawerLayout.closeDrawer(GravityCompat.START)
                } else {
                    // Si el menú está cerrado, permite que el sistema retroceda fragmentos
                    isEnabled = false
                    onBackPressedDispatcher.onBackPressed()
                    isEnabled = true
                }
            }
        })

        // --- 4. NAVEGACIÓN LATERAL (DRAWER) ---
        navLateral.setNavigationItemSelectedListener { menuItem ->
            when (menuItem.itemId) {
                R.id.nav_perfil -> {
                    supportFragmentManager.beginTransaction()
                        .replace(R.id.Fragment_Header, PerfilFragment())
                        .addToBackStack(null)
                        .commit()
                }
                R.id.nav_ajustes -> Toast.makeText(this, "Ajustes", Toast.LENGTH_SHORT).show()
                R.id.nav_soporte -> Toast.makeText(this, "Soporte", Toast.LENGTH_SHORT).show()
                R.id.nav_admin_panel -> {
                    Toast.makeText(this, "Panel de Administración", Toast.LENGTH_SHORT).show()
                }
                R.id.nav_salir -> finish()
            }
            drawerLayout.closeDrawer(GravityCompat.START)
            true
        }

        // --- 5. NAVEGACIÓN INFERIOR (BOTTOM NAV) ---
        navInferior.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.bot_inicio -> {
                    mostrarTarjetas()
                }
                R.id.bot_explorar -> {
                    limpiarPantalla()
                    Toast.makeText(this, "Explorar", Toast.LENGTH_SHORT).show()
                }
                R.id.bot_notificaciones -> {
                    limpiarPantalla()
                    Toast.makeText(this, "Notificaciones", Toast.LENGTH_SHORT).show()
                }
                R.id.bot_admin_gestion -> {
                    limpiarPantalla()
                    Toast.makeText(this, "Gestión de Inventario", Toast.LENGTH_SHORT).show()
                }
            }
            true
        }
    }

    // Oculta o muestra opciones según el rol obtenido de Supabase
    private fun actualizarMenusSegunRol(
        rol: String,
        navLateral: NavigationView,
        navInferior: BottomNavigationView
    ) {
        val isAdmin = rol.equals("admin", ignoreCase = true)

        navLateral.menu.findItem(R.id.nav_admin_panel)?.isVisible = isAdmin
        navInferior.menu.findItem(R.id.bot_admin_gestion)?.isVisible = isAdmin

        if (isAdmin) {
            Toast.makeText(this, "Modo Administrador Activo", Toast.LENGTH_SHORT).show()
        }
    }

    // Muestra el fragmento de productos principal
    private fun mostrarTarjetas() {
        supportFragmentManager.beginTransaction()
            .replace(R.id.Fragment_Header, FragmentoSeccionProductos())
            .commit()
    }

    // Limpia el FrameLayout para cargar otros fragmentos
    private fun limpiarPantalla() {
        val fragmento = supportFragmentManager.findFragmentById(R.id.Fragment_Header)
        if (fragmento != null) {
            supportFragmentManager.beginTransaction()
                .remove(fragmento)
                .commit()
        }
    }
}