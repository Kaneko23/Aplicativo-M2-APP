package com.example.calculadoratrabalho2

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.ComponentActivity
import android.content.res.ColorStateList
import android.graphics.Color
class CalculatorActivity : ComponentActivity() {

    private lateinit var edtA: EditText
    private lateinit var edtB: EditText

    private lateinit var btnSomar: Button
    private lateinit var btnSubtrair: Button
    private lateinit var btnMultiplicar: Button
    private lateinit var btnDividir: Button
    private lateinit var btnCompartilhar: Button

    private lateinit var txtResultado: TextView

    private var mensagemCompartilhar = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_calculator)

        edtA = findViewById(R.id.edtA)
        edtB = findViewById(R.id.edtB)

        btnSomar = findViewById(R.id.btnSomar)
        btnSubtrair = findViewById(R.id.btnSubtrair)
        btnMultiplicar = findViewById(R.id.btnMultiplicar)
        btnDividir = findViewById(R.id.btnDividir)
        btnCompartilhar = findViewById(R.id.btnCompartilhar)

        txtResultado = findViewById(R.id.txtResultado)

        habilitarBotoes(false)

        val observadorCampos = object : TextWatcher {

            override fun beforeTextChanged(
                s: CharSequence?,
                start: Int,
                count: Int,
                after: Int
            ) {
            }

            override fun onTextChanged(
                s: CharSequence?,
                start: Int,
                before: Int,
                count: Int
            ) {
                verificarCampos()
            }

            override fun afterTextChanged(s: Editable?) {
            }
        }

        edtA.addTextChangedListener(observadorCampos)
        edtB.addTextChangedListener(observadorCampos)

        btnSomar.setOnClickListener {
            calcular("mais")
        }

        btnSubtrair.setOnClickListener {
            calcular("menos")
        }

        btnMultiplicar.setOnClickListener {
            calcular("vezes")
        }

        btnDividir.setOnClickListener {
            calcular("dividido por")
        }

        btnCompartilhar.setOnClickListener {
            compartilharResultado()
        }
    }

    private fun verificarCampos() {
        val campoApreenchido = edtA.text.toString().isNotBlank()
        val campoBpreenchido = edtB.text.toString().isNotBlank()

        val podeCalcular = campoApreenchido && campoBpreenchido

        habilitarBotoes(podeCalcular)

        if (!podeCalcular) {
            btnCompartilhar.visibility = View.GONE
            txtResultado.visibility = View.GONE
            txtResultado.text = ""
        }
    }

    private fun habilitarBotoes(habilitar: Boolean) {
        val corAtiva = Color.parseColor("#2563EB")
        val corInativa = Color.parseColor("#4B5563")

        val corAtual = if (habilitar) corAtiva else corInativa

        btnSomar.isEnabled = habilitar
        btnSubtrair.isEnabled = habilitar
        btnMultiplicar.isEnabled = habilitar
        btnDividir.isEnabled = habilitar

        btnSomar.backgroundTintList = ColorStateList.valueOf(corAtual)
        btnSubtrair.backgroundTintList = ColorStateList.valueOf(corAtual)
        btnMultiplicar.backgroundTintList = ColorStateList.valueOf(corAtual)
        btnDividir.backgroundTintList = ColorStateList.valueOf(corAtual)

        val transparencia = if (habilitar) 1.0f else 0.55f

        btnSomar.alpha = transparencia
        btnSubtrair.alpha = transparencia
        btnMultiplicar.alpha = transparencia
        btnDividir.alpha = transparencia
    }

    private fun calcular(operacaoTexto: String) {
        val a = edtA.text.toString().toDoubleOrNull()
        val b = edtB.text.toString().toDoubleOrNull()

        if (a == null || b == null) {
            Toast.makeText(
                this,
                "Digite valores válidos.",
                Toast.LENGTH_SHORT
            ).show()
            return
        }

        if (operacaoTexto == "dividido por" && b == 0.0) {
            Toast.makeText(
                this,
                "Não é possível dividir por zero.",
                Toast.LENGTH_SHORT
            ).show()
            return
        }

        val resultado = when (operacaoTexto) {
            "mais" -> a + b
            "menos" -> a - b
            "vezes" -> a * b
            else -> a / b
        }

        txtResultado.visibility = View.VISIBLE
        txtResultado.text = "Resultado\n$resultado"

        mensagemCompartilhar =
            "Oi! Você sabia que $a $operacaoTexto $b é igual a $resultado?"

        btnCompartilhar.visibility = View.VISIBLE
    }

    private fun compartilharResultado() {
        val intent = Intent(Intent.ACTION_SEND)

        intent.type = "text/plain"

        intent.putExtra(
            Intent.EXTRA_TEXT,
            mensagemCompartilhar
        )

        startActivity(
            Intent.createChooser(
                intent,
                "Compartilhar resultado"
            )
        )
    }
}