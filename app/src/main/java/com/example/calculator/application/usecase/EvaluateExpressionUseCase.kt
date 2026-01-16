package com.example.calculator.application.usecase

import com.example.calculator.domain.model.Calculator
import javax.inject.Inject

class EvaluateExpressionUseCase @Inject constructor(
    private val calculator: Calculator
) {
    /** 入力文字列を評価して、結果を文字列で返す */
    operator fun invoke(inputExpr: String): String {
        // 先頭のマイナスを「単項マイナス」として扱うため、
        // 先頭に 0 を追加して二項として解釈できるようにする
        val expr = if (inputExpr.startsWith("-")) {
            "0$inputExpr" // "-1×2" → "0-1×2"
        } else {
            inputExpr
        }

        calculator.clear()

        return try {
            parseAndInputExpression(expr)
            val result = calculator.evaluate()
            // 小数点以下を .0 なしで表示
            result.toString().removeSuffix(".0")
        } catch (e: Exception) {
            "Error"
        }
    }

    /**
     * 式をパースして、数値と演算子を正しく分離してCalculatorに入力する
     */
    private fun parseAndInputExpression(expr: String) {
        val operators = setOf('+', '-', '×', '÷', '*', '/', '%')
        var i = 0
        val numberBuffer = StringBuilder()

        while (i < expr.length) {
            val ch = expr[i]

            when {
                // 数字または小数点の場合、数値バッファに追加
                ch.isDigit() || ch == '.' -> {
                    numberBuffer.append(ch)
                }
                // 演算子の場合
                ch in operators -> {
                    // 数値バッファに値があれば、数値として入力
                    if (numberBuffer.isNotEmpty()) {
                        calculator.inputNumberString(numberBuffer.toString())
                        numberBuffer.clear()
                    }
                    calculator.inputOperator(ch)
                }
                // その他の文字は無視
                else -> {
                    // 無効な文字は無視するが、数値バッファはクリアしない
                }
            }
            i++
        }

        // 最後に数値バッファに値があれば、数値として入力
        if (numberBuffer.isNotEmpty()) {
            calculator.inputNumberString(numberBuffer.toString())
        }
    }
}
