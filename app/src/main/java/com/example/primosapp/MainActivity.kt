package com.example.primosapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etNumero = findViewById<EditText>(R.id.etNumero)
        val btnCalcular = findViewById<Button>(R.id.btnCalcular)
        val tvResultado = findViewById<TextView>(R.id.tvResultado)


        btnCalcular.setOnClickListener {

            val entrada = etNumero.text.toString().trim()

            try {
                val numero = entrada.toInt()
                // Aquí va la lógica para calcular números primos
                if (numero <= 0) {
                    Toast.makeText(this, "Introduce un número positivo", Toast.LENGTH_SHORT).show()
                } else {
                    val primos = calcularPrimos(numero)
                    tvResultado.text = if (primos.isEmpty()) {
                        "No hay primos menores que $numero"
                    } else {
                        primos.joinToString(", ")
                    }
                }
            } catch (e: NumberFormatException) {
                Toast.makeText(this, "El dato introducido no es un número", Toast.LENGTH_SHORT)
                    .show()
            }
        }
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