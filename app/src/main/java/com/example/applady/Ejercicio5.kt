package com.example.applady

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class Ejercicio5 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.ejercicio5)
        pantalla = findViewById(R.id.tvPantalla)
        configurarNumeros()
        configurarOperaciones()
    }

    private lateinit var pantalla: TextView
    private var numeroAnterior = 0.0
    private var operacion = ""
    private var nuevoNumero = true

    // Fun que escribe los números (y el punto) en la pantalla
    fun configurarNumeros() {
        val ids = listOf(R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3, R.id.btn4,
            R.id.btn5, R.id.btn6, R.id.btn7, R.id.btn8, R.id.btn9, R.id.btnPunto)
        for (id in ids) {
            val boton = findViewById<Button>(id)
            boton.setOnClickListener() {
                val tecla = boton.text.toString()
                if (nuevoNumero) {
                    pantalla.text = if (tecla == ".") "0." else tecla
                    nuevoNumero = false
                } else if (!(tecla == "." && pantalla.text.contains("."))) {
                    pantalla.append(tecla)
                }
            }
        }
    }

    // Fun que da acción a + - × ÷ = y C
    fun configurarOperaciones() {
        val operaciones = mapOf(R.id.btnSumar to "+", R.id.btnRestar to "-",
            R.id.btnMultiplicar to "×", R.id.btnDividir to "÷")
        for ((id, simbolo) in operaciones) {
            findViewById<Button>(id).setOnClickListener() {
                calcular()
                operacion = simbolo
            }
        }
        findViewById<Button>(R.id.btnIgual).setOnClickListener() {
            calcular()
            operacion = ""
        }
        findViewById<Button>(R.id.btnLimpiar).setOnClickListener() {
            pantalla.text = "0"
            numeroAnterior = 0.0
            operacion = ""
            nuevoNumero = true
        }
    }

    // Fun que hace la operación pendiente y muestra el resultado
    fun calcular() {
        val actual = pantalla.text.toString().toDoubleOrNull() ?: 0.0
        if (!nuevoNumero || operacion.isEmpty()) {
            numeroAnterior = when (operacion) {
                "+" -> numeroAnterior + actual
                "-" -> numeroAnterior - actual
                "×" -> numeroAnterior * actual
                "÷" -> if (actual == 0.0) Double.NaN else numeroAnterior / actual
                else -> actual
            }
        }
        pantalla.text = when {
            numeroAnterior.isNaN() -> "Error"
            numeroAnterior % 1.0 == 0.0 -> numeroAnterior.toLong().toString()
            else -> numeroAnterior.toString()
        }
        if (numeroAnterior.isNaN()) numeroAnterior = 0.0
        nuevoNumero = true
    }
}
