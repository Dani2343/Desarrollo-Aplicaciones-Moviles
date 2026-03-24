package com.example.actividad2.Activities.UI.Inicio

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.actividad2.Activities.UI.Auth.Login
import com.example.actividad2.Activities.UI.Auth.Registro
import com.example.actividad2.R

class Home : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        // 1. Configuración del Botón "Comienza" (Hacia Login)
        val btnComienza = findViewById<Button>(R.id.button_home_ComienzaVortex)
        btnComienza?.setOnClickListener {
            val intent = Intent(this, Login::class.java)
            startActivity(intent)
        }

        // 2. Configuración del Texto "Regístrate" (Hacia Registro)
        // Asegúrate de que en activity_home.xml el ID sea "Registrate_home"
        val txtRegistro = findViewById<TextView>(R.id.Registrate_home)
        txtRegistro?.setOnClickListener {
            val intent = Intent(this, Registro::class.java)
            startActivity(intent)
        }
    }
}