package com.example.kmcalculator

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

// Tela inicial de boas-vindas do aplicativo
class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge() // Configura a tela para ocupar toda a área (borda a borda)
        setContentView(R.layout.activity_main) // Conecta o arquivo de código com o layout XML activity_main
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Referência do botão "Próximo" na tela de boas-vindas
        val buttonCalcular = findViewById<Button>(R.id.buttonCalcular)

        // Configura a ação de clique no botão "Próximo"
        buttonCalcular.setOnClickListener {
            // Cria a Intent para navegar da MainActivity para a primeira etapa (DistanciaActivity)
            val intent = Intent(this, DistanciaActivity::class.java)
            startActivity(intent) // Abre a nova tela
        }
    }
}