package com.example.kmcalculator

import android.view.MenuItem
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.appbar.MaterialToolbar

// Etapa 2: Tela onde o usuário digita o consumo do veículo em KM/L
class ConsumoPorLitroActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_consumo_por_litro) // Associa ao layout XML activity_consumo_por_litro
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Recebe o dado da distância repassado da tela anterior
        val distancia = intent.getDoubleExtra("distancia", 0.0)

        // Referências dos componentes do layout
        val toolbar = findViewById<MaterialToolbar>(R.id.materialToolbar)
        setSupportActionBar(toolbar)

        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.setDisplayShowHomeEnabled(true)

        val edtConsumo = findViewById<EditText>(R.id.editTextNumber2)
        val buttonProximo = findViewById<Button>(R.id.button2)

        // Ação ao clicar no botão "Próximo"
        buttonProximo.setOnClickListener {
            val consumoStr = edtConsumo.text.toString()

            // Validação: verifica se o campo de consumo não está vazio
            if (consumoStr.isNotEmpty()) {
                val consumo = consumoStr.toDouble()

                // Garante que o consumo seja maior que zero para evitar divisão por zero no cálculo
                if (consumo > 0.0) {
                    // Cria a Intent para a próxima tela (PrecoCombustivelActivity2)
                    val intent = Intent(this, PrecoCombustivelActivity2::class.java)

                    // Repassa a distância que veio da tela anterior e o consumo atual
                    intent.putExtra("distancia", distancia)
                    intent.putExtra("consumo", consumo)

                    startActivity(intent) // Abre a próxima tela enviando os 2 dados
                } else {
                    Toast.makeText(this, "O consumo deve ser maior que zero", Toast.LENGTH_SHORT).show()
                }
            } else {
                Toast.makeText(this, "Digite o consumo do veículo", Toast.LENGTH_SHORT).show()
            }
        }
    }

//Ação de voltar
    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            android.R.id.home -> {
                finish()
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }
}