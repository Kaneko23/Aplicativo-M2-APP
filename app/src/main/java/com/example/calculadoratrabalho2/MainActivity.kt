package com.example.calculadoratrabalho2

import android.app.AlertDialog
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.ComponentActivity

class MainActivity : ComponentActivity() {

    private lateinit var edtCpf: EditText
    private lateinit var edtSenha: EditText
    private lateinit var btnEntrar: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_main)

        edtCpf = findViewById(R.id.edtCpf)
        edtSenha = findViewById(R.id.edtSenha)
        btnEntrar = findViewById(R.id.btnEntrar)

        btnEntrar.setOnClickListener {
            val cpf = edtCpf.text.toString()
            val senha = edtSenha.text.toString()

            if (cpf == "12345678900" && senha == "1234") {
                val intent = Intent(this, CalculatorActivity::class.java)
                startActivity(intent)
            } else {
                AlertDialog.Builder(this)
                    .setTitle("Erro")
                    .setMessage("CPF ou senha inválidos")
                    .setPositiveButton("OK", null)
                    .show()
            }
        }
    }
}