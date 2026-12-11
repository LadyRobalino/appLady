package com.example.applady

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        saludar()
        saludar2()
        IrVentanaHome()
        configurarIconos()
        IrEjercicios()
    }

    // Fun que conecta cada botón de la botonera con su ejercicio del taller
    fun IrEjercicios() {
        val ventanas = mapOf(
            R.id.btnEjercicio1 to Ejercicio1::class.java,
            R.id.btnEjercicio2 to Ejercicio2::class.java,
            R.id.btnEjercicio3 to Ejercicio3::class.java,
            R.id.btnEjercicio4 to Ejercicio4::class.java,
            R.id.btnEjercicio5 to Ejercicio5::class.java
        )
        for ((idBoton, ventana) in ventanas) {
            findViewById<Button>(idBoton).setOnClickListener() {
                val irEjercicio = Intent(this, ventana)
                startActivity(irEjercicio)
            }
        }
    }

    // Fun que me permite saludar en el layout
    fun saludar() {
        val txtSaludo = findViewById<TextView>(R.id.txtSaludo)
        txtSaludo.text = getString(R.string.saludo)
    }

    // Fun que saluda al presionar el Botón de prueba
    fun saludar2() {
        val btnPrueba = findViewById<Button>(R.id.btnPrueba)
        btnPrueba.setOnClickListener() {
            Toast.makeText(this, getString(R.string.msg_prueba), Toast.LENGTH_SHORT).show()
        }
    }

    // Fun que me permite ir a la ventana HOME
    fun IrVentanaHome() {
        val btnHome = findViewById<Button>(R.id.btnHome)
        btnHome.setOnClickListener() {
            val irHome = Intent(this, HOME::class.java)
            startActivity(irHome)
        }
    }

    // Fun que da acción a los 3 íconos de accesos rápidos
    fun configurarIconos() {
        findViewById<LinearLayout>(R.id.iconoAcademico).setOnClickListener() {
            mostrarMensaje(getString(R.string.icono_academico))
        }
        findViewById<LinearLayout>(R.id.iconoHorario).setOnClickListener() {
            mostrarMensaje(getString(R.string.icono_horario))
        }
        findViewById<LinearLayout>(R.id.iconoCampus).setOnClickListener() {
            mostrarMensaje(getString(R.string.icono_campus))
        }
    }

    // Fun auxiliar para mostrar un mensaje corto
    fun mostrarMensaje(texto: String) {
        Toast.makeText(this, texto, Toast.LENGTH_SHORT).show()
    }
}
