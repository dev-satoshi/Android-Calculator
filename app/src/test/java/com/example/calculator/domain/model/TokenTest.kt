package com.example.calculator.domain.model

import org.junit.Assert.*
import org.junit.Test

class TokenTest {

    @Test
    fun `Numberトークンは正しい値を保持すること`() {
        val number = Token.Number(5.0)
        assertEquals(5.0, number.value, 0.001)
    }

    @Test
    fun `Numberトークンは小数点を含む値を保持すること`() {
        val number = Token.Number(3.14)
        assertEquals(3.14, number.value, 0.001)
    }

    @Test
    fun `Numberトークンは負の値を保持すること`() {
        val number = Token.Number(-5.0)
        assertEquals(-5.0, number.value, 0.001)
    }

    @Test
    fun `Numberトークンはゼロを保持すること`() {
        val number = Token.Number(0.0)
        assertEquals(0.0, number.value, 0.001)
    }

    @Test
    fun `Operatorトークンは正しい演算子を保持すること`() {
        val operator = Token.Operator('+')
        assertEquals('+', operator.op)
    }

    @Test
    fun `Operatorトークンはすべてのサポートされている演算子を保持すること`() {
        val operators = listOf('+', '-', '×', '÷', '*', '/', '%')
        operators.forEach { op ->
            val token = Token.Operator(op)
            assertEquals(op, token.op)
        }
    }

    @Test
    fun `同じ値を持つNumberトークンは等しいこと`() {
        val number1 = Token.Number(5.0)
        val number2 = Token.Number(5.0)
        assertEquals(number1, number2)
    }

    @Test
    fun `異なる値を持つNumberトークンは等しくないこと`() {
        val number1 = Token.Number(5.0)
        val number2 = Token.Number(3.0)
        assertNotEquals(number1, number2)
    }

    @Test
    fun `同じ演算子を持つOperatorトークンは等しいこと`() {
        val operator1 = Token.Operator('+')
        val operator2 = Token.Operator('+')
        assertEquals(operator1, operator2)
    }

    @Test
    fun `異なる演算子を持つOperatorトークンは等しくないこと`() {
        val operator1 = Token.Operator('+')
        val operator2 = Token.Operator('-')
        assertNotEquals(operator1, operator2)
    }

    @Test
    fun `NumberトークンとOperatorトークンは等しくないこと`() {
        val number = Token.Number(5.0)
        val operator = Token.Operator('+')
        assertNotEquals(number, operator)
    }

    @Test
    fun `Numberトークンは正しいtoString表現を持つこと`() {
        val number = Token.Number(5.0)
        val toString = number.toString()
        assertTrue(toString.contains("5.0") || toString.contains("Number"))
    }

    @Test
    fun `Operatorトークンは正しいtoString表現を持つこと`() {
        val operator = Token.Operator('+')
        val toString = operator.toString()
        assertTrue(toString.contains("+") || toString.contains("Operator"))
    }

    @Test
    fun `NumberトークンはTokenインターフェースを実装すること`() {
        val number: Token = Token.Number(5.0)
        assertTrue(number is Token.Number)
    }

    @Test
    fun `OperatorトークンはTokenインターフェースを実装すること`() {
        val operator: Token = Token.Operator('+')
        assertTrue(operator is Token.Operator)
    }

    @Test
    fun `Numberトークンのdata classは分割代入をサポートすること`() {
        val number = Token.Number(5.0)
        val (value) = number
        assertEquals(5.0, value, 0.001)
    }

    @Test
    fun `Operatorトークンのdata classは分割代入をサポートすること`() {
        val operator = Token.Operator('+')
        val (op) = operator
        assertEquals('+', op)
    }
}
