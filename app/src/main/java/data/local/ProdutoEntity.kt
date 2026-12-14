package com.example.appestoque.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "tabela_estoque")
data class ProdutoEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val nomeProduto: String,
    val quantidade: Int,
    val preco: Double,
    val categoria: String
)