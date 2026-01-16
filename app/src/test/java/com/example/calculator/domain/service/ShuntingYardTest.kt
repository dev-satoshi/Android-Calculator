package com.example.calculator.domain.service

import com.example.calculator.domain.model.ShuntingYard
import com.example.calculator.domain.model.Token
import org.junit.Assert.*
import org.junit.Test

class ShuntingYardTest {

    @Test
    fun `computeは簡単な加算に対して正しい結果を返すこと`() {
        val tokens = listOf(
            Token.Number(5.0),
            Token.Operator('+'),
            Token.Number(3.0)
        )
        val shuntingYard = ShuntingYard(tokens)
        val result = shuntingYard.compute()
        assertEquals(8.0, result, 0.001)
    }

    @Test
    fun `computeは簡単な減算に対して正しい結果を返すこと`() {
        val tokens = listOf(
            Token.Number(5.0),
            Token.Operator('-'),
            Token.Number(3.0)
        )
        val shuntingYard = ShuntingYard(tokens)
        val result = shuntingYard.compute()
        assertEquals(2.0, result, 0.001)
    }

    @Test
    fun `computeは簡単な乗算に対して正しい結果を返すこと`() {
        val tokens = listOf(
            Token.Number(5.0),
            Token.Operator('×'),
            Token.Number(3.0)
        )
        val shuntingYard = ShuntingYard(tokens)
        val result = shuntingYard.compute()
        assertEquals(15.0, result, 0.001)
    }

    @Test
    fun `computeは簡単な除算に対して正しい結果を返すこと`() {
        val tokens = listOf(
            Token.Number(6.0),
            Token.Operator('÷'),
            Token.Number(3.0)
        )
        val shuntingYard = ShuntingYard(tokens)
        val result = shuntingYard.compute()
        assertEquals(2.0, result, 0.001)
    }

    @Test
    fun `computeは剰余演算に対して正しい結果を返すこと`() {
        val tokens = listOf(
            Token.Number(7.0),
            Token.Operator('%'),
            Token.Number(3.0)
        )
        val shuntingYard = ShuntingYard(tokens)
        val result = shuntingYard.compute()
        assertEquals(1.0, result, 0.001)
    }

    @Test
    fun `computeは演算子の優先順位を尊重すること`() {
        // 2 + 3 * 4 = 2 + 12 = 14
        val tokens = listOf(
            Token.Number(2.0),
            Token.Operator('+'),
            Token.Number(3.0),
            Token.Operator('×'),
            Token.Number(4.0)
        )
        val shuntingYard = ShuntingYard(tokens)
        val result = shuntingYard.compute()
        assertEquals(14.0, result, 0.001)
    }

    @Test
    fun `computeは同じ優先順位の演算子に対して左結合を処理すること`() {
        // 10 - 3 - 2 = 7 - 2 = 5
        val tokens = listOf(
            Token.Number(10.0),
            Token.Operator('-'),
            Token.Number(3.0),
            Token.Operator('-'),
            Token.Number(2.0)
        )
        val shuntingYard = ShuntingYard(tokens)
        val result = shuntingYard.compute()
        assertEquals(5.0, result, 0.001)
    }

    @Test
    fun `computeは複雑な式を処理できること`() {
        // 2 + 3 * 4 - 5 = 2 + 12 - 5 = 14 - 5 = 9
        val tokens = listOf(
            Token.Number(2.0),
            Token.Operator('+'),
            Token.Number(3.0),
            Token.Operator('×'),
            Token.Number(4.0),
            Token.Operator('-'),
            Token.Number(5.0)
        )
        val shuntingYard = ShuntingYard(tokens)
        val result = shuntingYard.compute()
        assertEquals(9.0, result, 0.001)
    }

    @Test
    fun `computeは空のトークンに対して0を返すこと`() {
        val tokens = emptyList<Token>()
        val shuntingYard = ShuntingYard(tokens)
        val result = shuntingYard.compute()
        assertEquals(0.0, result, 0.001)
    }

    @Test
    fun `computeは単一の数値を処理できること`() {
        val tokens = listOf(Token.Number(5.0))
        val shuntingYard = ShuntingYard(tokens)
        val result = shuntingYard.compute()
        assertEquals(5.0, result, 0.001)
    }

    @Test
    fun `computeはゼロ除算を処理できること`() {
        val tokens = listOf(
            Token.Number(5.0),
            Token.Operator('÷'),
            Token.Number(0.0)
        )
        val shuntingYard = ShuntingYard(tokens)
        val result = shuntingYard.compute()
        assertTrue(result.isInfinite() || result.isNaN())
    }

    @Test
    fun `computeは小数点を含む数値を処理できること`() {
        val tokens = listOf(
            Token.Number(2.5),
            Token.Operator('+'),
            Token.Number(3.7)
        )
        val shuntingYard = ShuntingYard(tokens)
        val result = shuntingYard.compute()
        assertEquals(6.2, result, 0.001)
    }
}
