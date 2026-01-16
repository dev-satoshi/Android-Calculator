package com.example.calculator.application.usecase

import com.example.calculator.domain.model.Calculator
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test

class EvaluateExpressionUseCaseTest {

    private lateinit var calculator: Calculator
    private lateinit var useCase: EvaluateExpressionUseCase

    @Before
    fun setUp() {
        calculator = Calculator()
        useCase = EvaluateExpressionUseCase(calculator)
    }

    @Test
    fun `invokeは簡単な加算を評価できること`() {
        val result = useCase("5+3")
        assertEquals("8", result)
    }

    @Test
    fun `invokeは簡単な減算を評価できること`() {
        val result = useCase("5-3")
        assertEquals("2", result)
    }

    @Test
    fun `invokeは簡単な乗算を評価できること`() {
        val result = useCase("5×3")
        assertEquals("15", result)
    }

    @Test
    fun `invokeは簡単な除算を評価できること`() {
        val result = useCase("6÷3")
        assertEquals("2", result)
    }

    @Test
    fun `invokeは演算子の優先順位を正しく処理できること`() {
        val result = useCase("2+3×4")
        assertEquals("14", result) // 2 + 12 = 14
    }

    @Test
    fun `invokeは先頭の負の数を正しく処理できること`() {
        val result = useCase("-5+3")
        assertEquals("-2", result) // 0 - 5 + 3 = -2
    }

    @Test
    fun `invokeは小数点を含む数値を処理できること`() {
        val result = useCase("2.5+3.7")
        assertEquals("6.2", result)
    }

    @Test
    fun `invokeは整数結果の末尾のゼロを削除すること`() {
        val result = useCase("5+3")
        assertEquals("8", result) // "8.0"ではない
    }

    @Test
    fun `invokeは無効な式に対してErrorを返すこと`() {
        val result = useCase("++")
        assertEquals("Error", result)
    }

    @Test
    fun `invokeは無効な文字を無視すること`() {
        val result = useCase("5a+3b")
        assertEquals("8", result) // "a"と"b"は無視される
    }

    @Test
    fun `invokeは空の式を処理できること`() {
        val result = useCase("")
        assertEquals("0", result)
    }

    @Test
    fun `invokeは剰余演算を処理できること`() {
        val result = useCase("7%3")
        assertEquals("1", result)
    }

    @Test
    fun `invokeは複数の演算子を処理できること`() {
        val result = useCase("10-3-2")
        assertEquals("5", result) // 10 - 3 - 2 = 5
    }

    @Test
    fun `invokeは複雑な式を処理できること`() {
        val result = useCase("2+3×4-5")
        assertEquals("9", result) // 2 + 12 - 5 = 9
    }

    @Test
    fun `invokeは小数点を含む結果の除算を処理できること`() {
        val result = useCase("5÷2")
        assertEquals("2.5", result)
    }
}
