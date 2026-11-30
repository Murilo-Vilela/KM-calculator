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

// Etapa 1: Tela onde o usuário digita a distância da viagem em KM
class DistanciaActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_distancia) // Associa ao layout XML activity_distancia
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Referências dos componentes do layout (campo de texto e botão)
        val toolbar = findViewById<MaterialToolbar>(R.id.toolbar_distancia)
        setSupportActionBar(toolbar)

        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.setDisplayShowHomeEnabled(true)

        val edtDistancia = findViewById<EditText>(R.id.editTextNumber)
        val buttonProxima = findViewById<Button>(R.id.button)

        // Ação ao clicar no botão "Próximo"
        buttonProxima.setOnClickListener {
            val distanciaStr = edtDistancia.text.toString()

            // Validação: verifica se o usuário digitou algum valor no campo
            if (distanciaStr.isNotEmpty()) {
                val distancia = distanciaStr.toDouble() // Converte o texto em número decimal (Double)

                // Cria a Intent para avançar para a próxima tela (ConsumoPorLitroActivity)
                val intent = Intent(this, ConsumoPorLitroActivity::class.java)

                // Passa o dado da distância usando a chave "distancia"
                intent.putExtra("distancia", distancia)

                startActivity(intent) // Abre a próxima tela enviando a distância
            } else {
                // Mensagem de aviso se o campo estiver vazio
                Toast.makeText(this, "Digite a distância da viagem", Toast.LENGTH_SHORT).show()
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