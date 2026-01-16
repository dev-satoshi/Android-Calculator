package com.example.calculator.presentation.viewmodel

import com.example.calculator.application.usecase.EvaluateExpressionUseCase
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.mockito.Mock
import org.mockito.junit.MockitoJUnitRunner
import org.mockito.kotlin.whenever

@OptIn(ExperimentalCoroutinesApi::class)
@RunWith(MockitoJUnitRunner::class)
class CalculatorViewModelTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    @Mock
    private lateinit var evaluateExpressionUseCase: EvaluateExpressionUseCase

    private lateinit var viewModel: CalculatorViewModel

    @Before
    fun setUp() {
        viewModel = CalculatorViewModel(evaluateExpressionUseCase)
    }

    @Test
    fun `初期状態は空であること`() {
        val state = viewModel.uiState.value
        assertEquals("", state.expression)
        assertEquals("", state.result)
    }

    @Test
    fun `onInputは文字を式に追加すること`() {
        viewModel.onInput("5")
        val state = viewModel.uiState.value
        assertEquals("5", state.expression)
        assertEquals("", state.result)
    }

    @Test
    fun `onInputは複数の文字を追加すること`() {
        viewModel.onInput("5")
        viewModel.onInput("+")
        viewModel.onInput("3")
        val state = viewModel.uiState.value
        assertEquals("5+3", state.expression)
    }

    @Test
    fun `onInputは入力が追加されたときに結果をクリアすること`() {
        // 初期結果を設定
        viewModel.onInput("5")
        viewModel.onInput("+")
        viewModel.onInput("3")
        runTest {
            whenever(evaluateExpressionUseCase("5+3")).thenReturn("8")
            viewModel.onEvaluate()
            advanceUntilIdle()

            // 新しい入力を追加
            viewModel.onInput("2")
            val state = viewModel.uiState.value
            assertEquals("5+32", state.expression)
            assertEquals("", state.result)
        }
    }

    @Test
    fun `onDeleteは最後の文字を削除すること`() {
        viewModel.onInput("5")
        viewModel.onInput("+")
        viewModel.onInput("3")
        viewModel.onDelete()
        val state = viewModel.uiState.value
        assertEquals("5+", state.expression)
    }

    @Test
    fun `onDeleteは式が空の場合は何もしないこと`() {
        viewModel.onDelete()
        val state = viewModel.uiState.value
        assertEquals("", state.expression)
    }

    @Test
    fun `onDeleteは結果をクリアすること`() {
        viewModel.onInput("5")
        viewModel.onInput("+")
        viewModel.onInput("3")
        runTest {
            whenever(evaluateExpressionUseCase("5+3")).thenReturn("8")
            viewModel.onEvaluate()
            advanceUntilIdle()

            viewModel.onDelete()
            val state = viewModel.uiState.value
            assertEquals("5+", state.expression)
            assertEquals("", state.result)
        }
    }

    @Test
    fun `onClearは状態を初期状態にリセットすること`() {
        viewModel.onInput("5")
        viewModel.onInput("+")
        viewModel.onInput("3")
        viewModel.onClear()
        val state = viewModel.uiState.value
        assertEquals("", state.expression)
        assertEquals("", state.result)
    }

    @Test
    fun `onEvaluateはユースケースを呼び出して結果を更新すること`() = runTest {
        viewModel.onInput("5")
        viewModel.onInput("+")
        viewModel.onInput("3")

        whenever(evaluateExpressionUseCase("5+3")).thenReturn("8")
        viewModel.onEvaluate()
        advanceUntilIdle()

        val state = viewModel.uiState.value
        assertEquals("5+3", state.expression)
        assertEquals("8", state.result)
    }

    @Test
    fun `onPlusMinusは式が正の数の場合にマイナス記号を追加すること`() {
        viewModel.onInput("5")
        viewModel.onPlusMinus()
        val state = viewModel.uiState.value
        assertEquals("-5", state.expression)
        assertEquals("", state.result)
    }

    @Test
    fun `onPlusMinusは式が負の数の場合にマイナス記号を削除すること`() {
        viewModel.onInput("-")
        viewModel.onInput("5")
        viewModel.onPlusMinus()
        val state = viewModel.uiState.value
        assertEquals("5", state.expression)
    }

    @Test
    fun `onPlusMinusは式が空の場合は何もしないこと`() {
        viewModel.onPlusMinus()
        val state = viewModel.uiState.value
        assertEquals("", state.expression)
    }

    @Test
    fun `onPlusMinusは結果をクリアすること`() {
        viewModel.onInput("5")
        viewModel.onInput("+")
        viewModel.onInput("3")
        runTest {
            whenever(evaluateExpressionUseCase("5+3")).thenReturn("8")
            viewModel.onEvaluate()
            advanceUntilIdle()

            viewModel.onPlusMinus()
            val state = viewModel.uiState.value
            assertEquals("-5+3", state.expression)
            assertEquals("", state.result)
        }
    }
}
