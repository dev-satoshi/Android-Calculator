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
            expr.forEach { ch ->
                when {
                    ch.isDigit() || ch == '.' -> calculator.inputNumber(ch)
                    ch in listOf('+','-','×','÷','*','/','%') -> calculator.inputOperator(ch)
                    else -> { /* ignore */ }
                }
            }
            val result = calculator.evaluate()
            // 小数点以下を .0 なしで表示
            result.toString().removeSuffix(".0")
        } catch (e: Exception) {
            "Error"
        }
    }
}
