package com.example.financeflow2.ui

import android.app.DatePickerDialog
import android.content.Context
import android.os.Bundle
import android.view.inputmethod.InputMethodManager
import android.widget.Button
import android.widget.EditText
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.example.financeflow2.R
import com.example.financeflow2.model.Movimentacao
import com.example.financeflow2.viewmodel.MainViewModel
import java.util.Calendar

class CadastroActivity : AppCompatActivity() {
    private lateinit var viewModel: MainViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cadastro)

        viewModel = ViewModelProvider(this)[MainViewModel::class.java]

        val etDescricao = findViewById<EditText>(R.id.etDescricao)
        val etValor = findViewById<EditText>(R.id.etValor)
        val etData = findViewById<EditText>(R.id.etData)
        val rgTipo = findViewById<RadioGroup>(R.id.rgTipo)
        val btnSalvar = findViewById<Button>(R.id.btnSalvar)

        // 1. Força o foco no campo descrição
        etDescricao.requestFocus()
        etDescricao.post {
            val imm = getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
            imm.showSoftInput(etDescricao, InputMethodManager.SHOW_IMPLICIT)
        }

        // 2. Configura o campo Data com DatePickerDialog
        etData.setOnClickListener {
            val calendar = Calendar.getInstance()
            val year = calendar.get(Calendar.YEAR)
            val month = calendar.get(Calendar.MONTH)
            val day = calendar.get(Calendar.DAY_OF_MONTH)

            DatePickerDialog(this, { _, selectedYear, selectedMonth, selectedDay ->
                val dataFormatada = String.format("%02d/%02d/%04d", selectedDay, selectedMonth + 1, selectedYear)
                etData.setText(dataFormatada)
            }, year, month, day).show()
        }

        // Pré-preenche a data atual
        val calendar = Calendar.getInstance()
        val dataAtual = String.format("%02d/%02d/%04d",
            calendar.get(Calendar.DAY_OF_MONTH),
            calendar.get(Calendar.MONTH) + 1,
            calendar.get(Calendar.YEAR))
        etData.setText(dataAtual)

        // 3. Lógica do botão Salvar
        btnSalvar.setOnClickListener {
            val descricao = etDescricao.text.toString().trim()
            val valorTexto = etValor.text.toString().replace(",", ".") // troca vírgula por ponto
            val valor = valorTexto.toDoubleOrNull() ?: 0.0
            val data = etData.text.toString()

            val selectedId = rgTipo.checkedRadioButtonId
            val radioButton = findViewById<RadioButton>(selectedId)
            val tipo = radioButton?.text.toString()

            if (descricao.isEmpty()) {
                Toast.makeText(this, "Por favor, preencha a descrição", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (valor == 0.0) {
                Toast.makeText(this, "Por favor, insira um valor válido", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (tipo.isEmpty()) {
                Toast.makeText(this, "Por favor, selecione o tipo (Receita ou Despesa)", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val novaMovimentacao = Movimentacao(
                descricao = descricao,
                valor = valor,
                data = data,
                tipo = tipo
            )

            viewModel.adicionarMovimentacao(novaMovimentacao)

            // Fecha o teclado antes de finalizar
            val imm = getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
            imm.hideSoftInputFromWindow(currentFocus?.windowToken, 0)

            finish()
        }
    }
}