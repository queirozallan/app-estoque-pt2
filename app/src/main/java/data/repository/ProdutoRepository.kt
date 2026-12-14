package com.example.appestoque.data.repository

import com.example.appestoque.data.local.ProdutoEntity
import com.example.appestoque.data.local.ProdutoLocalDataSource
import com.example.appestoque.data.remote.ProdutoApi
import com.example.appestoque.data.remote.ProdutoRemoteDataSource
import kotlinx.coroutines.flow.Flow

class ProdutoRepository(
    private val localDataSource: ProdutoLocalDataSource,
    private val remoteDataSource: ProdutoRemoteDataSource
) {
    fun observarEstoqueLocal(): Flow<List<ProdutoEntity>> {
        return localDataSource.listarTodos()
    }

    suspend fun inicializarDadosDemonstracaoSeVazio() {
        if (localDataSource.contar() == 0) {
            localDataSource.inserirTodos(
                listOf(
                    ProdutoEntity(
                        nomeProduto = "Teclado",
                        quantidade = 10,
                        preco = 89.90,
                        categoria = "Periféricos"
                    ),
                    ProdutoEntity(
                        nomeProduto = "Mouse",
                        quantidade = 25,
                        preco = 49.90,
                        categoria = "Periféricos"
                    ),
                    ProdutoEntity(
                        nomeProduto = "Monitor",
                        quantidade = 5,
                        preco = 799.00,
                        categoria = "Monitores"
                    )
                )
            )
        }
    }

    suspend fun buscarCatalogoExterno(): List<ProdutoApi> {
        return remoteDataSource.listarProdutosExternos()
    }
}
