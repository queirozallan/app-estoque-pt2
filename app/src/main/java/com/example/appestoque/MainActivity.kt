package com.example.appestoque

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.appestoque.data.local.AppDatabase
import com.example.appestoque.data.local.ProdutoLocalDataSource
import com.example.appestoque.data.remote.ApiService
import com.example.appestoque.data.remote.ProdutoRemoteDataSource
import com.example.appestoque.data.repository.ProdutoRepository
import com.example.appestoque.ui.EstoqueViewModel
import com.example.appestoque.ui.navigation.AppNavegacao

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val database = AppDatabase.obterInstancia(applicationContext)
        val localDataSource = ProdutoLocalDataSource(database.produtoDao())
        val remoteDataSource = ProdutoRemoteDataSource(ApiService.criar())
        val repository = ProdutoRepository(
            localDataSource = localDataSource,
            remoteDataSource = remoteDataSource
        )

        setContent {
            val viewModel: EstoqueViewModel = viewModel(
                factory = EstoqueViewModel.factory(repository)
            )
            AppNavegacao(viewModel = viewModel)
        }
    }
}

//declarativas e dispara ações
//iniciar tela
