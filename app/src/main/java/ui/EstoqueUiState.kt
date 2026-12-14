package com.example.appestoque.ui

import com.example.appestoque.data.local.ProdutoEntity
import com.example.appestoque.data.remote.ProdutoApi

data class EstoqueUiState(
    val produtosLocais: List<ProdutoEntity> = emptyList(),
    val carregandoLocal: Boolean = false,
    val erroLocal: String? = null,
    val produtosApi: List<ProdutoApi> = emptyList(),
    val carregandoApi: Boolean = false,
    val erroApi: String? = null
)

//flags de carregamentos e erros
