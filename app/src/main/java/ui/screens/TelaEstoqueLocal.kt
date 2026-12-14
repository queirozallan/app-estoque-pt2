package com.example.appestoque.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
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
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.appestoque.ui.EstoqueViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TelaEstoqueLocal(viewModel: EstoqueViewModel, onVoltar: () -> Unit) {
    val uiState by viewModel.uiState.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Estoque local (Room)") },
                navigationIcon = { TextButton(onClick = onVoltar) { Text("Voltar") } }
            )
        }
    ) { padding ->
        when {
            uiState.carregandoLocal -> {
                CircularProgressIndicator(modifier = Modifier.padding(padding).padding(16.dp))
            }
            uiState.erroLocal != null -> {
                Text(
                    text = uiState.erroLocal ?: "Erro desconhecido",
                    color = MaterialTheme.colorScheme.error,
                    modifier = Modifier.padding(padding).padding(16.dp)
                )
            }
            uiState.produtosLocais.isEmpty() -> {
                Text("Nenhum produto encontrado.", modifier = Modifier.padding(padding).padding(16.dp))
            }
            else -> {
                LazyColumn(modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp)) {
                    items(uiState.produtosLocais, key = { it.id }) { produto ->
                        Card(modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp)) {
                            Column(modifier = Modifier.padding(16.dp)) {
                                Text(produto.nomeProduto, style = MaterialTheme.typography.titleMedium)
                                Text("Categoria: ${produto.categoria}")
                                Text("Quantidade: ${produto.quantidade}")
                                Text("Preço: R$ ${"%.2f".format(produto.preco)}")
                            }
                        }
                    }
                }
            }
        }
    }
}
