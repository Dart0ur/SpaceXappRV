package com.example.spacexapp.ui.list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.spacexapp.data.repository.RocketRepository
import com.example.spacexapp.domain.model.Rocket
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class RocketListUiState(
    val rockets: List<Rocket> = emptyList(),
    val filteredRockets: List<Rocket> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null,
    val searchQuery: String = ""
)

@HiltViewModel
class RocketListViewModel @Inject constructor(
    private val repository: RocketRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(RocketListUiState())
    val uiState: StateFlow<RocketListUiState> = _uiState.asStateFlow()

    init { loadRockets() }

    fun loadRockets() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }
            repository.getRockets()
                .onSuccess { rockets ->
                    _uiState.update {
                        it.copy(rockets = rockets, filteredRockets = rockets, isLoading = false)
                    }
                }
                .onFailure { e ->
                    _uiState.update { it.copy(isLoading = false, error = e.message ?: "Error") }
                }
        }
    }

    fun onSearchQueryChanged(query: String) {
        val normalized = query.trim().lowercase().replace(Regex("\\s+"), " ")
        _uiState.update { state ->
            val filtered = if (normalized.isBlank()) state.rockets
            else state.rockets.filter {
                it.name.lowercase().contains(normalized) ||
                        it.country.lowercase().contains(normalized)
            }
            state.copy(searchQuery = query, filteredRockets = filtered)
        }
    }
}

