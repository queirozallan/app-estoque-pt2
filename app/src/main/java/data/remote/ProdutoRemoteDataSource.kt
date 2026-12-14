package com.example.appestoque.data.remote

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class ProdutoRemoteDataSource(
    private val apiService: ApiService
) {
    suspend fun listarProdutosExternos(): List<ProdutoApi> = withContext(Dispatchers.IO) {
        apiService.listarProdutosExternos().products
    }
}
