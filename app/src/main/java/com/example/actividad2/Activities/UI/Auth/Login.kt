package com.example.actividad2.Activities.UI.Auth

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import com.example.actividad2.Activities.UI.Main.MainActivity
import com.example.actividad2.R

class Login : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        // 1. Buscamos el botón de ingresar por su ID
        // (Asegúrate de que en activity_login.xml el ID sea button_login o el que tú pusiste)
        val btnIngresar = findViewById<Button>(R.id.button_login)

        // 2. Programamos el clic
        btnIngresar?.setOnClickListener {
            // Creamos el "puente" (Intent) desde esta pantalla hacia el MainActivity
            val intent = Intent(this, MainActivity::class.java)

            // Iniciamos la navegación
            startActivity(intent)

            // Cerramos el Login para que al dar "atrás" no regrese aquí, sino que salga de la app
            finish()
        }
    }
}