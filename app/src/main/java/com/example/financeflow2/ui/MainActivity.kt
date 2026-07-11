package com.example.financeflow2.ui

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.financeflow2.R
import com.example.financeflow2.ui.adapter.MovimentacaoAdapter
import com.example.financeflow2.viewmodel.MainViewModel
import com.google.android.material.floatingactionbutton.FloatingActionButton
import java.text.NumberFormat
import java.util.Locale

class MainActivity : AppCompatActivity() {
    private val viewModel: MainViewModel by viewModels()
    private lateinit var adapter: MovimentacaoAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val rvMovimentacoes = findViewById<RecyclerView>(R.id.rvMovimentacoes)
        val tvSaldo = findViewById<TextView>(R.id.tvSaldo)

        adapter = MovimentacaoAdapter(emptyList())
        rvMovimentacoes.adapter = adapter
        rvMovimentacoes.layoutManager = LinearLayoutManager(this)

        val btnAdd = findViewById<FloatingActionButton>(R.id.fabAdd)
        btnAdd.setOnClickListener {
            startActivity(Intent(this, CadastroActivity::class.java))
        }

        viewModel.todasMovimentacoes.observe(this) { lista ->
            adapter.atualizarLista(lista)

            // Calcula o saldo
            var saldo = 0.0
            for (mov in lista) {
                if (mov.tipo == "Receita") {
                    saldo += mov.valor
                } else {
                    saldo -= mov.valor
                }
            }

            // Formata o saldo no padrão brasileiro (R$ 1.234,56)
            val formatador = NumberFormat.getCurrencyInstance(Locale("pt", "BR"))
            tvSaldo.text = formatador.format(saldo)
        }
    }
}