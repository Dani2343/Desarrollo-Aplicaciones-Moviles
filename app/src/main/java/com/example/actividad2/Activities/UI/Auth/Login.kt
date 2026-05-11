package com.example.actividad2.Activities.UI.Auth

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.actividad2.Activities.UI.Main.MainActivity
import com.example.actividad2.Activities.UI.SupabaseClient
import com.example.actividad2.R
import io.github.jan.supabase.auth.auth
import io.github.jan.supabase.auth.providers.builtin.Email
import kotlinx.coroutines.launch

class Login : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        // 1. Referencias a los inputs del XML
        val etCorreo = findViewById<EditText>(R.id.et_login_correo) // Verifica estos IDs en tu XML
        val etClave = findViewById<EditText>(R.id.et_login_clave)
        val btnIngresar = findViewById<Button>(R.id.button_login)

        // 2. Programamos el clic con validación real
        btnIngresar?.setOnClickListener {
            val correo = etCorreo.text.toString().trim()
            val clave = etClave.text.toString().trim()

            // Validación básica inicial
            if (correo.isEmpty() || clave.isEmpty()) {
                Toast.makeText(this, "Por favor completa todos los campos", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Usamos lifecycleScope porque la autenticación es una función suspendida (red)
            lifecycleScope.launch {
                try {
                    // Intentamos hacer login en Supabase
                    SupabaseClient.client.auth.signInWith(Email) {
                        email = correo
                        password = clave
                    }

                    // Si llega aquí, el login fue exitoso
                    Toast.makeText(this@Login, "Bienvenido", Toast.LENGTH_SHORT).show()

                    val intent = Intent(this@Login, MainActivity::class.java)
                    startActivity(intent)
                    finish()

                } catch (e: Exception) {
                    // Si hay error (usuario no existe, clave mal, etc.) cae aquí
                    android.util.Log.e("LOGIN_ERROR", e.message ?: "Error desconocido")
                    Toast.makeText(this@Login, "Usuario o contraseña incorrectos", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }
}