package com.example.rezventix.ui

import android.os.Bundle
import android.widget.ImageView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.drawerlayout.widget.DrawerLayout
import androidx.fragment.app.Fragment
import com.example.rezventix.R
import com.example.rezventix.ui.main.perfil.PerfilFragment
import com.example.rezventix.ui.main.productos.CarritoFragment
import com.example.rezventix.ui.main.productos.HomeFragment
import com.example.rezventix.ui.main.productos.ReservasFragment
import com.google.android.material.bottomnavigation.BottomNavigationView

class MainActivity : AppCompatActivity() {

    private lateinit var drawerLayout: DrawerLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val toolbar = findViewById<Toolbar>(R.id.toolbar2)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayShowTitleEnabled(false) // Oculta título por defecto

        val iconSearch       = findViewById<ImageView>(R.id.iconSearch)
        val iconNotification = findViewById<ImageView>(R.id.iconNotification)
        val iconUser         = findViewById<ImageView>(R.id.iconUser)

        iconSearch.setOnClickListener {
        }

        iconNotification.setOnClickListener {
        }

        iconUser.setOnClickListener {
            cargarFragment(PerfilFragment())
            findViewById<BottomNavigationView>(R.id.bottom_nav)
                .selectedItemId = R.id.nav_perfil
        }

        drawerLayout = findViewById(R.id.drawable_layout)

        val bottomNav = findViewById<BottomNavigationView>(R.id.bottom_nav)

        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_inicio   -> cargarFragment(HomeFragment())
                R.id.nav_reservas -> cargarFragment(ReservasFragment())
                R.id.nav_carrito  -> cargarFragment(CarritoFragment())
                R.id.nav_perfil   -> cargarFragment(PerfilFragment())
            }
            true
        }

        cargarFragment(HomeFragment())
        bottomNav.selectedItemId = R.id.nav_inicio
    }

    private fun cargarFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.contenedor, fragment)
            .commit()
    }
}