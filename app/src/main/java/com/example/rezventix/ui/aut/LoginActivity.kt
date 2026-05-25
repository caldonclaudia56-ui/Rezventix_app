package com.example.rezventix.ui.aut

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.rezventix.R
import com.example.rezventix.ui.MainActivity

class LoginActivity : AppCompatActivity() {

    private lateinit var tvRegistrarse: TextView
    private lateinit var btnInicioSesion: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        tvRegistrarse = findViewById(R.id.tv_registrarse)
        tvRegistrarse.setOnClickListener {
            startActivity(Intent(this, RegistroActivity::class.java))
            finish()
        }

        btnInicioSesion = findViewById(R.id.button_inicio_sesion)
        btnInicioSesion.setOnClickListener {
            startActivity(Intent(this, MainActivity::class.java))
            finish()
        }
    }
}