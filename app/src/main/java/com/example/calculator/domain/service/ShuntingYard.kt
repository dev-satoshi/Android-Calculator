package com.example.calculator.domain.model

/**
 * Shunting Yard アルゴリズムでトークンリストを RPN に変換し、計算結果を返す
 */
class ShuntingYard(private val tokens: List<Token>) {

    fun compute(): Double {
        val output = mutableListOf<Token>()
        val ops = ArrayDeque<Token.Operator>()

        // 優先度
        val prec = mapOf('+' to 1, '-' to 1,
                         '×' to 2, '÷' to 2, '*' to 2, '/' to 2,
                         '%' to 2)

        // トークンを RPN 形式に変換
        for (t in tokens) {
            when (t) {
                is Token.Number -> output += t
                is Token.Operator -> {
                    while (ops.isNotEmpty() && prec[ops.last().op]!! >= prec[t.op]!!) {
                        output += ops.removeLast()
                    }
                    ops += t
                }
            }
        }
        while (ops.isNotEmpty()) {
            output += ops.removeLast()
        }

        // RPN を評価
        val stack = ArrayDeque<Double>()
        for (t in output) {
            when (t) {
                is Token.Number -> stack += t.value
                is Token.Operator -> {
                    val b = stack.removeLastOrNull() ?: error("Invalid RPN")
                    val a = stack.removeLastOrNull() ?: error("Invalid RPN")
                    val res = when (t.op) {
                        '+', '＋' -> a + b
                        '-', '−' -> a - b
                        '×', '*' -> a * b
                        '÷', '/' -> a / b
                        '%'       -> a % b
                        else      -> error("Unknown operator ${t.op}")
                    }
                    stack += res
                }
            }
        }
        return stack.lastOrNull() ?: 0.0
    }
}
