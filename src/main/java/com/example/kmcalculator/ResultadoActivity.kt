package com.example.kmcalculator

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

// Tela Final: Exibe o resultado dentro do container e o resumo dos dados digitados
class ResultadoActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_resultado) // Associa ao layout XML activity_resultado
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // 1. Recebe os 3 dados repassados das telas anteriores através das chaves da Intent
        val distancia = intent.getDoubleExtra("distancia", 0.0)
        val consumo = intent.getDoubleExtra("consumo", 0.0)
        val preco = intent.getDoubleExtra("preco", 0.0)

        // 2. Realiza os cálculos do combustível e custo total
        val litrosNecessarios = distancia / consumo
        val custoTotal = litrosNecessarios * preco

        // 3. Referências das TextViews do container de resultado (topo)
        val tvCustoTotal = findViewById<TextView>(R.id.tvCustoTotal)
        val tvLitrosNecessarios = findViewById<TextView>(R.id.tvLitrosNecessarios)

        // 4. Referências das TextViews dos dados inseridos pelo usuário (abaixo)
        val tvPrecoInserido = findViewById<TextView>(R.id.tvPrecoInserido)
        val tvConsumoInserido = findViewById<TextView>(R.id.tvConsumoInserido)
        val tvDistanciaInserida = findViewById<TextView>(R.id.tvDistanciaInserida)

        // 5. Referência do botão para recomeçar o cálculo
        val btnRecomecar = findViewById<Button>(R.id.btnRecomecar)

        // 6. Formatações limpas para os números (evita casas decimais desnecessárias)
        val custoFormatado = String.format(java.util.Locale.getDefault(), "%.2f", custoTotal)
        val precoFormatado = String.format(java.util.Locale.getDefault(), "%.2f", preco)

        val litrosFormatado = if ((litrosNecessarios % 1.0) == 0.0) {
            litrosNecessarios.toInt().toString()
        } else {
            String.format(java.util.Locale.getDefault(), "%.1f", litrosNecessarios)
        }

        val distanciaFormatada = if ((distancia % 1.0) == 0.0) {
            distancia.toInt().toString()
        } else {
            String.format(java.util.Locale.getDefault(), "%.1f", distancia)
        }

        val consumoFormatado = if ((consumo % 1.0) == 0.0) {
            consumo.toInt().toString()
        } else {
            String.format(java.util.Locale.getDefault(), "%.1f", consumo)
        }

        // 7. Atualiza os textos do container de resultado no topo
        tvCustoTotal.text = "R$ $custoFormatado"
        tvLitrosNecessarios.text = "Litros necessários: $litrosFormatado L"

        // 8. Atualiza os textos do resumo dos dados inseridos pelo usuário
        tvPrecoInserido.text = "Preço: R$ $precoFormatado"
        tvConsumoInserido.text = "Consumo: $consumoFormatado km/L"
        tvDistanciaInserida.text = "Distância: $distanciaFormatada km"

        // 9. Configura a ação do botão para reiniciar o aplicativo e fazer um novo cálculo
        btnRecomecar.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)

            // Limpa todo o histórico de telas anteriores para reiniciar do zero
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
        }
    }
}