package com.example.financeflow2.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import androidx.room.Room
import com.example.financeflow2.data.AppDatabase
import com.example.financeflow2.model.Movimentacao
import kotlinx.coroutines.launch

class MainViewModel(application: Application): AndroidViewModel(application) {
    // Inicializando o banco de dados
    private val db = Room.databaseBuilder(
        application,
        AppDatabase::class.java, "finance-db"
    ).build()

    private val dao = db.movimentacaoDao()

    // Expondo a lista para a UI observar automaticamente
    val todasMovimentacoes: LiveData<List<Movimentacao>> = dao.getAllMovimentacoes().asLiveData()

    // Função para inserir dados de forma segura (usando o viewModelScope)
    fun adicionarMovimentacao(movimentacao: Movimentacao) {
        viewModelScope.launch {
            dao.insert(movimentacao)
        }
    }

    // Função para excluir dados
    fun deletarMovimentacao(movimentacao: Movimentacao) {
        viewModelScope.launch {
            dao.delete(movimentacao)
        }
    }
}