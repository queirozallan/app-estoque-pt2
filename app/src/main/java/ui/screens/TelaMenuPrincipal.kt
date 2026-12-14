package com.example.appestoque.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TelaMenuPrincipal(
    onNavegarParaLocal: () -> Unit,
    onNavegarParaApi: () -> Unit
) {
    Scaffold(
        topBar = { TopAppBar(title = { Text("📦 Sistema de Controle de Estoque") }) }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(24.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(text = "Escolha a consulta desejada:", style = MaterialTheme.typography.titleMedium)

            Spacer(modifier = Modifier.height(24.dp))

            Button(onClick = onNavegarParaLocal, modifier = Modifier.fillMaxWidth().height(50.dp)) {
                Text("📦 Consultar Estoque Local (Room)")
            }

            Spacer(modifier = Modifier.height(16.dp))

            Button(onClick = onNavegarParaApi, modifier = Modifier.fillMaxWidth().height(50.dp)) {
                Text("🌐 Consultar Catálogo Externo (API)")
            }
        }
    }
}