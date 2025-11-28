package com.example.appcalculeimc

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import kotlin.math.pow

class MainActivity : AppCompatActivity() {

    private lateinit var etPeso: EditText
    private lateinit var etAltura: EditText
    private lateinit var tvResultado: TextView
    private lateinit var btCalcular: Button
    private lateinit var btLimpar: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        init()

        btCalcular.setOnClickListener {
            val pesoStr = etPeso.text.toString()
            val alturaStr = etAltura.text.toString()

            if (pesoStr.isEmpty()) {
                etPeso.error = "Peso deve ser informado."
                return@setOnClickListener
            }
            if (alturaStr.isEmpty()) {
                etAltura.error = "Altura deve ser informada."
                return@setOnClickListener
            }

            val peso = pesoStr.toDoubleOrNull()
            val altura = alturaStr.toDoubleOrNull()

            if (peso == null) {
                etPeso.error = "Peso inválido."
                return@setOnClickListener
            }
            if (altura == null || altura <= 0) {
                etAltura.error = "Altura inválida."
                return@setOnClickListener
            }

            val resultado = peso / altura.pow(2.0)

            val classificacao = when {
                resultado < 18.5 -> "Abaixo do peso"
                resultado < 25 -> "Peso normal"
                resultado < 30 -> "Sobrepeso"
                resultado < 35 -> "Obesidade grau 1"
                resultado < 40 -> "Obesidade grau 2"
                else -> "Obesidade grau 3"
            }

            tvResultado.text = "IMC: %.2f - %s".format(resultado, classificacao)

            //  Alterar a cor do texto conforme o IMC
            val cor = when {
                resultado < 18.5 -> ContextCompat.getColor(this, android.R.color.holo_blue_light)
                resultado < 25 -> ContextCompat.getColor(this, android.R.color.holo_green_dark)
                resultado < 30 -> ContextCompat.getColor(this, android.R.color.holo_orange_light)
                resultado < 35 -> ContextCompat.getColor(this, android.R.color.holo_red_light)
                resultado < 40 -> ContextCompat.getColor(this, android.R.color.holo_red_dark)
                else -> ContextCompat.getColor(this, android.R.color.black)
            }

            tvResultado.setTextColor(cor)
        }

        btLimpar.setOnClickListener {
            etPeso.text.clear()
            etAltura.text.clear()
            tvResultado.text = ""
            tvResultado.setTextColor(ContextCompat.getColor(this, android.R.color.black))
            etPeso.requestFocus()
        }
    }

    private fun init() {
        etPeso = findViewById(R.id.etPeso)
        etAltura = findViewById(R.id.etAltura)
        tvResultado = findViewById(R.id.tvResultado)
        btCalcular = findViewById(R.id.btCalcular)
        btLimpar = findViewById(R.id.btLimpar)
    }
}
