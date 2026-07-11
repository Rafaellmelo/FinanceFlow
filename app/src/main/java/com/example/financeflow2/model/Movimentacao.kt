package com.example.financeflow2.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "movimentacoes")
data class Movimentacao(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val descricao: String,
    val valor: Double,
    val data: String, // Você pode usar String por enquanto para facilitar a exibição
    val tipo: String  // "Receita" ou "Despesa"
)
