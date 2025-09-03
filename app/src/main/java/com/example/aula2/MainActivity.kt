package com.example.aula2

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.textfield.TextInputEditText
import com.google.android.material.textfield.TextInputLayout

class MainActivity : AppCompatActivity() {

    // Declaração das variáveis para os componentes da interface
    lateinit var textInputAlcool: TextInputLayout
    lateinit var editAlcool: TextInputEditText

    lateinit var textInputGasolina: TextInputLayout
    lateinit var editGasolina: TextInputEditText

    lateinit var btnCalcular: Button
    lateinit var textResultado: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        inicializarComponentesInterface()

        btnCalcular.setOnClickListener {
            calcularMelhorPreco() // agora chama a extension da MainActivity
        }

        // Certifique-se de que o root view do layout tem id @+id/main
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    private fun inicializarComponentesInterface() {
        textInputAlcool = findViewById(R.id.text_input_alcool)
        editAlcool = findViewById(R.id.editAlcool)

        textInputGasolina = findViewById(R.id.textInputGasolina)
        editGasolina = findViewById(R.id.editGasolina)

        btnCalcular = findViewById(R.id.btn_Calcular)
        textResultado = findViewById(R.id.textResultado)
    }
}

/** Utilitário simples para aceitar vírgula e ponto como separador decimal */
private fun String.toDoubleOrNullBR(): Double? =
    this.replace(",", ".").trim().toDoubleOrNull()

/** Agora calcularMelhorPreco é uma extension de MainActivity, podendo acessar as views */
private fun MainActivity.calcularMelhorPreco() {
    val precoAlcool = editAlcool.text?.toString().orEmpty()
    val precoGasolina = editGasolina.text?.toString().orEmpty()

    val camposOk = validarCampos(precoAlcool, precoGasolina)
    if (!camposOk) return

    val alcool = precoAlcool.toDoubleOrNullBR()
    if (alcool == null) {
        textInputAlcool.error = "Preço inválido"
        return
    }

    val gasolina = precoGasolina.toDoubleOrNullBR()
    if (gasolina == null) {
        textInputGasolina.error = "Preço inválido"
        return
    }
    if (gasolina == 0.0) {
        textInputGasolina.error = "Preço não pode ser 0"
        return
    }

    val resultado = alcool / gasolina
    textResultado.text = if (resultado >= 0.7) {
        "Melhor utilizar gasolina"
    } else {
        "Melhor utilizar álcool"
    }
}

private fun MainActivity.validarCampos(pAlcool: String, pGasolina: String): Boolean  {
    textInputAlcool.error = null
    textInputGasolina.error = null

    if (pAlcool.isBlank()){
        textInputAlcool.error = "Digite o preço do álcool"
        return false
    }
    if (pGasolina.isBlank()){
        textInputGasolina.error = "Digite o preço da gasolina"
        return false
    }
    return true
}
