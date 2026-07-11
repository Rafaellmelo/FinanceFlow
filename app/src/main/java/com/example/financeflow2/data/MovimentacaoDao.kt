package com.example.financeflow2.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import com.example.financeflow2.model.Movimentacao
import kotlinx.coroutines.flow.Flow

@Dao
interface MovimentacaoDao {
    @Query("SELECT * FROM movimentacoes ORDER BY data DESC")
    fun getAllMovimentacoes(): Flow<List<Movimentacao>>

    @Insert
    suspend fun insert(movimentacao: Movimentacao)

    @Delete
    suspend fun delete(movimentacao: Movimentacao)
}