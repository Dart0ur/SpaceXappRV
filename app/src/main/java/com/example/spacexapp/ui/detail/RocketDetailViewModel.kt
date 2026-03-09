package com.example.spacexapp.ui.detail

import androidx.lifecycle.SavedStateHandle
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

data class RocketDetailUiState(
    val rocket: Rocket? = null,
    val isLoading: Boolean = false,
    val error: String? = null
)

@HiltViewModel
class RocketDetailViewModel @Inject constructor(
    private val repository: RocketRepository,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val rocketId: String = checkNotNull(savedStateHandle["rocketId"])

    private val _uiState = MutableStateFlow(RocketDetailUiState())
    val uiState: StateFlow<RocketDetailUiState> = _uiState.asStateFlow()

    init { loadRocket() }

    fun loadRocket() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }
            repository.getRocketById(rocketId)
                .onSuccess { rocket ->
                    _uiState.update { it.copy(rocket = rocket, isLoading = false) }
                }
                .onFailure { e ->
                    _uiState.update { it.copy(isLoading = false, error = e.message) }
                }
        }
    }
}