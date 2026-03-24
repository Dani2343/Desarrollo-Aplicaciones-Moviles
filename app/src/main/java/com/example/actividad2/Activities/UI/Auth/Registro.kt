package com.example.actividad2.Activities.UI.Auth

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.actividad2.R

class Registro : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_registro)

        // Buscamos el ID. Si sale rojo, es que el XML no tiene ese nombre.
        val txtVolverLogin = findViewById<TextView>(R.id.txt_volver_login)

        txtVolverLogin?.setOnClickListener {
            // Esta es la forma correcta en Kotlin de llamar a otra Activity
            val intent = Intent(this, Login::class.java)
            startActivity(intent)
            finish()
        }
    }
}