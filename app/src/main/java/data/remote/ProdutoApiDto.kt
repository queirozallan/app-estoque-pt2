package com.example.appestoque.data.remote

data class RespostaApi(
    val products: List<ProdutoApi>
)

data class ProdutoApi(
    val id: Int,
    val title: String,
    val price: Double,
    val stock: Int,
    val brand: String?
)
