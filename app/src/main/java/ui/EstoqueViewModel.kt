package com.example.appestoque.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.appestoque.data.repository.ProdutoRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class EstoqueViewModel(
    private val repository: ProdutoRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(EstoqueUiState())
    val uiState: StateFlow<EstoqueUiState> = _uiState.asStateFlow()

    init {
        inicializarEObservarEstoqueLocal()
        carregarProdutosApi()
    }

    private fun inicializarEObservarEstoqueLocal() {
        viewModelScope.launch {
            _uiState.update { it.copy(carregandoLocal = true, erroLocal = null) }
            try {
                repository.inicializarDadosDemonstracaoSeVazio()
            } catch (e: Exception) {
                _uiState.update {
                    it.copy(
                        carregandoLocal = false,
                        erroLocal = "Erro ao inicializar o banco de dados local."
                    )
                }
            }

            repository.observarEstoqueLocal()
                .catch {
                    _uiState.update {
                        it.copy(
                            carregandoLocal = false,
                            erroLocal = "Erro ao ler os dados do estoque local."
                        )
                    }
                }
                .collect { listaProdutos ->
                    _uiState.update {
                        it.copy(
                            produtosLocais = listaProdutos,
                            carregandoLocal = false,
                            erroLocal = null
                        )
                    }
                }
        }
    }

    fun carregarProdutosApi() {
        viewModelScope.launch {
            _uiState.update { it.copy(carregandoApi = true, erroApi = null) }
            try {
                val produtos = repository.buscarCatalogoExterno()
                _uiState.update {
                    it.copy(
                        produtosApi = produtos,
                        carregandoApi = false,
                        erroApi = null
                    )
                }
            } catch (e: Exception) {
                _uiState.update {
                    it.copy(
                        carregandoApi = false,
                        erroApi = "Não foi possível carregar os produtos. Verifique sua conexão e tente novamente."
                    )
                }
            }
        }
    }

    companion object {
        fun factory(repository: ProdutoRepository): ViewModelProvider.Factory {
            return object : ViewModelProvider.Factory {
                @Suppress("UNCHECKED_CAST")
                override fun <T : ViewModel> create(modelClass: Class<T>): T {
                    return EstoqueViewModel(repository) as T
                }
            }
        }
    }
}

//factory
//corountines