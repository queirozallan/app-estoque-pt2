package com.example.appestoque.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface ProdutoDao {
    @Query("SELECT * FROM tabela_estoque")
    fun listarTodos(): Flow<List<ProdutoEntity>>

    @Query("SELECT COUNT(*) FROM tabela_estoque")
    suspend fun contar(): Int

    @Insert
    suspend fun inserirTodos(produtos: List<ProdutoEntity>)
}