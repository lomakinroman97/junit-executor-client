package com.example.send_kotlin_for_testing_app.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.send_kotlin_for_testing_app.data.model.ExecuteResponse
import com.example.send_kotlin_for_testing_app.data.repository.JUnitExecutorRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class MainUiState(
    val code: String = "",
    val isLoading: Boolean = false,
    val response: ExecuteResponse? = null,
    val error: String? = null
)

class MainViewModel(
    private val repository: JUnitExecutorRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(MainUiState())
    val uiState: StateFlow<MainUiState> = _uiState.asStateFlow()

    fun updateCode(code: String) {
        _uiState.value = _uiState.value.copy(code = code)
    }

    fun executeCode() {
        val code = _uiState.value.code.trim()
        if (code.isEmpty()) {
            _uiState.value = _uiState.value.copy(error = "Код не может быть пустым")
            return
        }

        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(
                isLoading = true,
                error = null,
                response = null
            )

            repository.executeCode(code).fold(
                onSuccess = { response ->
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        response = response,
                        error = null
                    )
                },
                onFailure = { exception ->
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        error = "Ошибка: ${exception.message ?: "Неизвестная ошибка"}",
                        response = null
                    )
                }
            )
        }
    }

    fun clearAll() {
        _uiState.value = MainUiState()
    }

    fun clearError() {
        _uiState.value = _uiState.value.copy(error = null)
    }
}
