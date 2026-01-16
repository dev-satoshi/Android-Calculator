package com.example.calculator.domain.model

import org.junit.Assert.*
import org.junit.Before
import org.junit.Test

class CalculatorTest {

    private lateinit var calculator: Calculator

    @Before
    fun setUp() {
        calculator = Calculator()
    }

    @Test
    fun `inputNumberは数値トークンを追加すること`() {
        calculator.inputNumber('5')
        val expression = calculator.asExpressionString()
        assertEquals("5", expression)
    }

    @Test
    fun `inputOperatorは演算子トークンを追加すること`() {
        calculator.inputNumber('5')
        calculator.inputOperator('+')
        calculator.inputNumber('3')
        val expression = calculator.asExpressionString()
        assertTrue(expression.contains("+"))
    }

    @Test
    fun `inputOperatorは演算子が連続している場合に例外を投げること`() {
        calculator.inputNumber('5')
        calculator.inputOperator('+')

        try {
            calculator.inputOperator('-')
            fail("IllegalStateExceptionが投げられるべき")
        } catch (e: IllegalStateException) {
            assertEquals("連続演算子", e.message)
        }
    }

    @Test
    fun `deleteは最後のトークンを削除すること`() {
        calculator.inputNumber('5')
        calculator.inputNumber('3')
        calculator.delete()
        val expression = calculator.asExpressionString()
        assertEquals("5", expression)
    }

    @Test
    fun `deleteはトークンが空の場合は何もしないこと`() {
        calculator.delete()
        val expression = calculator.asExpressionString()
        assertEquals("", expression)
    }

    @Test
    fun `clearはすべてのトークンを削除すること`() {
        calculator.inputNumber('5')
        calculator.inputOperator('+')
        calculator.inputNumber('3')
        calculator.clear()
        val expression = calculator.asExpressionString()
        assertEquals("", expression)
    }

    @Test
    fun `evaluateは加算に対して正しい結果を返すこと`() {
        calculator.inputNumber('5')
        calculator.inputOperator('+')
        calculator.inputNumber('3')
        val result = calculator.evaluate()
        assertEquals(8.0, result, 0.001)
    }

    @Test
    fun `evaluateは減算に対して正しい結果を返すこと`() {
        calculator.inputNumber('5')
        calculator.inputOperator('-')
        calculator.inputNumber('3')
        val result = calculator.evaluate()
        assertEquals(2.0, result, 0.001)
    }

    @Test
    fun `evaluateは乗算に対して正しい結果を返すこと`() {
        calculator.inputNumber('5')
        calculator.inputOperator('×')
        calculator.inputNumber('3')
        val result = calculator.evaluate()
        assertEquals(15.0, result, 0.001)
    }

    @Test
    fun `evaluateは除算に対して正しい結果を返すこと`() {
        calculator.inputNumber('6')
        calculator.inputOperator('÷')
        calculator.inputNumber('3')
        val result = calculator.evaluate()
        assertEquals(2.0, result, 0.001)
    }

    @Test
    fun `evaluateは複雑な式を処理できること`() {
        calculator.inputNumber('2')
        calculator.inputOperator('+')
        calculator.inputNumber('3')
        calculator.inputOperator('×')
        calculator.inputNumber('4')
        val result = calculator.evaluate()
        assertEquals(14.0, result, 0.001) // 2 + 3 * 4 = 2 + 12 = 14
    }

    @Test
    fun `asExpressionStringは式を正しくフォーマットすること`() {
        calculator.inputNumber('5')
        calculator.inputOperator('+')
        calculator.inputNumber('3')
        val expression = calculator.asExpressionString()
        assertTrue(expression.contains("5"))
        assertTrue(expression.contains("+"))
        assertTrue(expression.contains("3"))
    }
}
