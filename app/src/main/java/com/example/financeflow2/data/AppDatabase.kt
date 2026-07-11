package com.example.financeflow2.data

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.financeflow2.model.Movimentacao

@Database(entities = [Movimentacao::class], version = 1, exportSchema = false)
abstract class AppDatabase: RoomDatabase() {

    abstract fun movimentacaoDao(): MovimentacaoDao

}