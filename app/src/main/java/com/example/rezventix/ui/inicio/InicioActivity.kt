package com.example.rezventix.ui.inicio

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.rezventix.R
import com.example.rezventix.ui.aut.LoginActivity
import com.example.rezventix.ui.aut.RegistroActivity

class InicioActivity : AppCompatActivity() {

    private lateinit var buttonIngresar: Button
    private lateinit var registroInicio: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_inicio)

        buttonIngresar = findViewById(R.id.button_ingresar)

        buttonIngresar.setOnClickListener {

            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)
        }

        registroInicio = findViewById(R.id.registro_inicio)

        registroInicio.setOnClickListener {

            val intent = Intent(this, RegistroActivity::class.java)
            startActivity(intent)

            finish()
        }
    }
}