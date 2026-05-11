package com.example.actividad2.Activities.UI.Auth
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.actividad2.Activities.UI.SupabaseClient
import com.example.actividad2.R
import io.github.jan.supabase.auth.OtpType
import io.github.jan.supabase.auth.admin.AdminUserBuilder
import io.github.jan.supabase.auth.auth
import io.github.jan.supabase.auth.providers.builtin.Email
import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.postgrest.postgrest
import kotlinx.coroutines.launch
import kotlinx.serialization.Serializable

class Registro : AppCompatActivity() {

    private lateinit var etNombres: EditText
    private lateinit var etApellidos: EditText
    private lateinit var etCorreo: EditText
    private lateinit var etContrasena: EditText
    private lateinit var etReContrasena: EditText
    private lateinit var checkTerminos: CheckBox
    private lateinit var btnRegistro: Button
    private lateinit var tvCuenta: TextView

    @Serializable
    data class UsuarioData (
        val id: String,
        val nombres: String,
        val apellidos: String,
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_registro)

        // Buscamos el ID. Si sale rojo, es que el XML no tiene ese nombre.
        val txtVolverLogin = findViewById<TextView>(R.id.txt_volver_login)

        etNombres = findViewById(R.id.Nombres_Registro)
        etApellidos = findViewById(R.id.Apellidos_Registro)
        etCorreo = findViewById(R.id.Correo_Registro)
        etContrasena = findViewById(R.id.Contraseña_Registro)
        etReContrasena = findViewById(R.id.RepetirContraseña_Registro)
        btnRegistro = findViewById(R.id.Button_Registrarse)
        checkTerminos = findViewById(R.id.CheckTerminos_Registro)

        //ESCUCHAR EL BOTON DE REGISTRO //

        btnRegistro.setOnClickListener {
            val nombres = etNombres.text.toString().trim()
            val apellidos = etApellidos.text.toString().trim()
            val correo = etCorreo.text.toString().trim()
            val contrasena = etContrasena.text.toString().trim()
            val recontrasena = etReContrasena.text.toString().trim()


            // VALIDACIONES //

            if (nombres.isEmpty() || apellidos.isEmpty() || correo.isEmpty() || contrasena.isEmpty() || recontrasena.isEmpty()) {
                Toast.makeText(this, "Por favor, llenar todos los campos", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (contrasena.length < 8) {
                Toast.makeText(this, "La contraseña debe tener al menos 8 caracteres", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (contrasena != recontrasena){
                Toast.makeText(this, "Las contraseñas no coinciden, verifique nuevamente.", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (!checkTerminos.isChecked){
                Toast.makeText( this, "Por favor acepta los terminos y condiciones", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // REGISTRO EN SUPABASE //

            lifecycleScope.launch {
                try {

                    // PASO 1 Registrar el usuario en Supabase Auth
                    val resultado = SupabaseClient.client.auth.signUpWith(Email) {
                        email = correo
                        password = contrasena
                    }

                    // PASO 2 Guardar los datos adicionales
                    val userId = SupabaseClient.client.auth.currentUserOrNull()?.id ?: ""
                    SupabaseClient.client.postgrest["Usuarios"].insert(
                        UsuarioData(
                            id = userId,
                            nombres = nombres,
                            apellidos = apellidos,
                        )
                    )

                    // Paso 3 Redirigir el usuario al Login//
                    runOnUiThread {
                        Toast.makeText(this@Registro, "Registro exitoso", Toast.LENGTH_SHORT).show()
                        startActivity(Intent(this@Registro, Login::class.java))
                        finish()
                    }
                }
                catch (e: Exception) {
                    runOnUiThread {
                        Toast.makeText(this@Registro, "Error REAL: ${e.message}", Toast.LENGTH_LONG).show()
                    }
                }
            }
        }

        //Ya tienes cuenta? Volver al Login.//
        txtVolverLogin?.setOnClickListener {

            val intent = Intent(this, Login::class.java)
            startActivity(intent)
            finish()
        }
    }
}