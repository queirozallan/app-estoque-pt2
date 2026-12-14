package com.example.appestoque.data.remote

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET

interface ApiService {
    // Endpoint GET /products da API pública DummyJSON.
    @GET("products")
    suspend fun listarProdutosExternos(): RespostaApi

    companion object {
        private const val BASE_URL = "https://dummyjson.com/"

        fun criar(): ApiService = Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ApiService::class.java)
    }
}
