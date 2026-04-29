package com.leafcabral.calculadora_aposentadoria

import android.os.Bundle
import android.widget.ArrayAdapter
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.leafcabral.calculadora_aposentadoria.databinding.ActivityMainBinding

const val IDADE_MASCULINO = 65
const val IDADE_FEMININO = 62

class MainActivity : AppCompatActivity() {

	private lateinit var binding: ActivityMainBinding

	override fun onCreate(savedInstanceState: Bundle?) {
		super.onCreate(savedInstanceState)
		enableEdgeToEdge()

		binding = ActivityMainBinding.inflate(layoutInflater)
		setContentView(binding.root)

		configurarSpinner()

		binding.buttonCalcular.setOnClickListener{ calcularIdadeAposentadoria() }
	}


	fun configurarSpinner() {
		val sexos = listOf("Masculino", "Feminino")
		val spinnerAdapter = ArrayAdapter(
			this,
			android.R.layout.simple_spinner_item,
			sexos
		)
		spinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
		binding.spinnerSexo.adapter = spinnerAdapter

	}


	fun calcularIdadeAposentadoria() {
		val sexo = binding.spinnerSexo.selectedItem.toString().trim().lowercase()
		val idade = binding.editTextIdade.text.toString().toIntOrNull()
		if (idade == null) {
			binding.textResultado.text = "Informe uma idade"
			return
		}

		val resultado = if (sexo == "masculino") {
			IDADE_MASCULINO - idade
		} else {
			IDADE_FEMININO - idade
		}

		if (resultado > 0) {
			binding.textResultado.text = "Faltam $resultado anos para você se aposentar"
		}
		else {
			binding.textResultado.text = "Você já deveria estar aposentado"
		}
	}
}