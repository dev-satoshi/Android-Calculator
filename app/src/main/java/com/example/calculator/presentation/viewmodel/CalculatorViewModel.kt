package com.example.calculator.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.calculator.application.usecase.EvaluateExpressionUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class CalculatorState(
    val expression: String = "",
    val result: String = ""
)

@HiltViewModel
class CalculatorViewModel @Inject constructor(
    private val eval: EvaluateExpressionUseCase
): ViewModel() {

    private val _uiState = MutableStateFlow(CalculatorState())
    val uiState: StateFlow<CalculatorState> = _uiState

    fun onInput(char: String) {
        _uiState.value = _uiState.value.copy(
            expression = _uiState.value.expression + char,
            result = ""
        )
    }

    fun onDelete() {
        val expr = _uiState.value.expression
        _uiState.value = _uiState.value.copy(
            expression = if (expr.isNotEmpty()) expr.dropLast(1) else "",
            result = ""
        )
    }

    fun onClear() {
        _uiState.value = CalculatorState()
    }

    fun onEvaluate() {
        val expr = _uiState.value.expression
        viewModelScope.launch {
            val res = eval(expr)
            _uiState.value = _uiState.value.copy(result = res)
        }
    }

    /** プラス／マイナス切り替え */
    fun onPlusMinus() {
        val expr = _uiState.value.expression
        if (expr.isEmpty()) return
        // 現在の式全体の先頭に '-' を付け外し
        val newExpr = if (expr.startsWith("-")) expr.drop(1) else "-$expr"
        _uiState.value = _uiState.value.copy(
            expression = newExpr,
            result = ""
        )
    }
}

