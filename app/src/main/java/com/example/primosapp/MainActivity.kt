package com.example.primosapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    // Límite para que la app no se bloquee con números muy grandes
    private val limiteMaximo = 1000000

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etNumero = findViewById<EditText>(R.id.etNumero)
        val btnCalcular = findViewById<Button>(R.id.btnCalcular)
        val tvResultado = findViewById<TextView>(R.id.tvResultado)

        btnCalcular.setOnClickListener {
            try {
                val entrada = etNumero.text.toString().trim()

                if (entrada.isEmpty()) {
                    mostrarError(tvResultado, getString(R.string.error_vacio))
                    return@setOnClickListener
                }

                val numero = entrada.toIntOrNull()
                if (numero == null) {
                    mostrarError(tvResultado, getString(R.string.error_no_numero, entrada))
                    return@setOnClickListener
                }

                if (numero <= 0) {
                    mostrarError(tvResultado, getString(R.string.error_positivo))
                    return@setOnClickListener
                }

                if (numero > limiteMaximo) {
                    mostrarError(tvResultado, getString(R.string.error_limite))
                    return@setOnClickListener
                }

                val primos = calcularPrimos(numero)
                tvResultado.text = if (primos.isEmpty()) {
                    getString(R.string.sin_primos, numero)
                } else {
                    primos.joinToString(", ")
                }
            } catch (e: Exception) {
                // Cualquier error inesperado se muestra sin cerrar la app
                mostrarError(tvResultado, getString(R.string.error_inesperado, e.message ?: ""))
            }
        }
    }

    // Muestra el mensaje de error en la etiqueta y en un Toast
    private fun mostrarError(tvResultado: TextView, mensaje: String) {
        tvResultado.text = mensaje
        Toast.makeText(this, mensaje, Toast.LENGTH_SHORT).show()
    }

    private fun calcularPrimos(limite: Int): List<Int> {
        val primos = mutableListOf<Int>()
        for (n in 2 until limite) {
            if (esPrimo(n)) primos.add(n)
        }
        return primos
    }

    private fun esPrimo(n: Int): Boolean {
        if (n < 2) return false
        var i = 2
        while (i * i <= n) {
            if (n % i == 0) return false
            i++
        }
        return true
    }
}
