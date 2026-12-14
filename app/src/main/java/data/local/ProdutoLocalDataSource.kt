package com.example.appestoque.data.local

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext

class ProdutoLocalDataSource(
    private val produtoDao: ProdutoDao
) {
    fun listarTodos(): Flow<List<ProdutoEntity>> {
        return produtoDao.listarTodos()
    }

    suspend fun contar(): Int = withContext(Dispatchers.IO) {
        produtoDao.contar()
    }

    suspend fun inserirTodos(produtos: List<ProdutoEntity>) = withContext(Dispatchers.IO) {
        produtoDao.inserirTodos(produtos)
    }
}
