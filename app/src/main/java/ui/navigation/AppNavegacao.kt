package com.example.appestoque.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.appestoque.ui.EstoqueViewModel
import com.example.appestoque.ui.screens.TelaCatalogoExterno
import com.example.appestoque.ui.screens.TelaEstoqueLocal
import com.example.appestoque.ui.screens.TelaMenuPrincipal

@Composable
fun AppNavegacao(viewModel: EstoqueViewModel) {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "menu_principal") {
        composable("menu_principal") {
            TelaMenuPrincipal(
                onNavegarParaLocal = { navController.navigate("estoque_local") },
                onNavegarParaApi = { navController.navigate("catalogo_externo") }
            )
        }
        composable("estoque_local") {
            TelaEstoqueLocal(viewModel = viewModel, onVoltar = { navController.popBackStack() })
        }
        composable("catalogo_externo") {
            TelaCatalogoExterno(viewModel = viewModel, onVoltar = { navController.popBackStack() })
        }
    }
}