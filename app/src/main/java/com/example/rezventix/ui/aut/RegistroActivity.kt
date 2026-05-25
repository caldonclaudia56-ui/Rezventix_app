package com.example.rezventix.ui.aut

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.rezventix.R

class RegistroActivity : AppCompatActivity() {

    private lateinit var nombreEditText: EditText
    private lateinit var emailEditText: EditText
    private lateinit var passwordEditText: EditText
    private lateinit var confirmarPasswordEditText: EditText
    private lateinit var btnRegistrarse: Button
    private lateinit var tvIrLogin: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_registro)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        nombreEditText            = findViewById(R.id.nombre_registro)
        emailEditText             = findViewById(R.id.email_registro)
        passwordEditText          = findViewById(R.id.password_registro)
        confirmarPasswordEditText = findViewById(R.id.password_confirmar_registro)
        btnRegistrarse            = findViewById(R.id.button_registrarse)
        tvIrLogin                 = findViewById(R.id.tv_ir_login)

        btnRegistrarse.setOnClickListener {

            val nombre = nombreEditText.text.toString().trim()
            val email = emailEditText.text.toString().trim()
            val password = passwordEditText.text.toString()
            val confirmar = confirmarPasswordEditText.text.toString()

            if (nombre.isEmpty() || email.isEmpty() ||
                password.isEmpty() || confirmar.isEmpty()) {

                Toast.makeText(
                    this,
                    getString(R.string.registro_error_campos),
                    Toast.LENGTH_SHORT
                ).show()

                return@setOnClickListener
            }

            if (password != confirmar) {

                Toast.makeText(
                    this,
                    getString(R.string.registro_error_contrasenas),
                    Toast.LENGTH_SHORT
                ).show()

                return@setOnClickListener
            }

            if (password.length < 6) {

                Toast.makeText(
                    this,
                    getString(R.string.registro_error_longitud),
                    Toast.LENGTH_SHORT
                ).show()

                return@setOnClickListener
            }

            Toast.makeText(
                this,
                getString(R.string.registro_exito),
                Toast.LENGTH_SHORT
            ).show()
        }

        tvIrLogin.setOnClickListener {
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
        }
    }
}