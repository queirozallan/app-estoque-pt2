package com.example.appestoque.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.appestoque.ui.EstoqueViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TelaCatalogoExterno(viewModel: EstoqueViewModel, onVoltar: () -> Unit) {
    val uiState by viewModel.uiState.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Catálogo externo (Retrofit)") },
                navigationIcon = { TextButton(onClick = onVoltar) { Text("Voltar") } },
                actions = { TextButton(onClick = { viewModel.carregarProdutosApi() }) { Text("Atualizar") } }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            when {
                uiState.carregandoApi -> CircularProgressIndicator()
                uiState.erroApi != null -> {
                    Text(
                        text = uiState.erroApi ?: "Erro desconhecido",
                        color = MaterialTheme.colorScheme.error
                    )
                    Button(onClick = { viewModel.carregarProdutosApi() }) { Text("Tentar novamente") }
                }
                uiState.produtosApi.isEmpty() -> Text("Nenhum produto retornado pela API.")
                else -> LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(bottom = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(uiState.produtosApi, key = { it.id }) { produto ->
                        Card(modifier = Modifier.fillMaxWidth()) {
                            Column(modifier = Modifier.padding(16.dp)) {
                                Text(produto.title, style = MaterialTheme.typography.titleMedium)
                                Text("Marca: ${produto.brand ?: "Não informada"}")
                                Text("Preço: $ ${produto.price}")
                                Text("Estoque disponível: ${produto.stock}")
                            }
                        }
                    }
                }
            }
        }
    }
}
