package com.example.kmcalculator

import android.content.Intent
import android.os.Bundle
import android.view.MenuItem
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.appbar.MaterialToolbar

// Etapa 3: Tela onde o usuário digita o preço por litro do combustível
class PrecoCombustivelActivity2 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_preco_combustivel2) // Associa ao layout XML activity_preco_combustivel2
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Recebe a distância e o consumo acumulados das duas telas anteriores
        val distancia = intent.getDoubleExtra("distancia", 0.0)
        val consumo = intent.getDoubleExtra("consumo", 0.0)

        // Referências dos componentes do layout
        val toolbar = findViewById<MaterialToolbar>(R.id.toolbar_preco_combustivel)
        setSupportActionBar(toolbar)

        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.setDisplayShowHomeEnabled(true)

        val edtPrecoCombustivel = findViewById<EditText>(R.id.edtPrecoCombustivel)
        val btnCalcular = findViewById<Button>(R.id.btnPrecoCombustivel)

        // Ação ao clicar no botão "Calcular"
        btnCalcular.setOnClickListener {
            val precoStr = edtPrecoCombustivel.text.toString()

            // Validação: verifica se o preço foi preenchido
            if (precoStr.isNotEmpty()) {
                val preco = precoStr.toDouble()

                // Cria a Intent para abrir a tela final de resultado (ResultadoActivity)
                val intent = Intent(this, ResultadoActivity::class.java)

                // Repassa os 3 dados acumulados (distância, consumo e preço)
                intent.putExtra("distancia", distancia)
                intent.putExtra("consumo", consumo)
                intent.putExtra("preco", preco)

                startActivity(intent) // Abre a tela final com os 3 valores
            } else {
                Toast.makeText(this, "Digite o preço do combustível", Toast.LENGTH_SHORT).show()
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