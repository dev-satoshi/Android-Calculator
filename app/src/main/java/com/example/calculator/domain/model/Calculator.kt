package com.example.calculator.domain.model

import com.example.calculator.domain.model.Token
import com.example.calculator.domain.model.ShuntingYard

class Calculator {
  private val tokens = ArrayDeque<Token>()

  // 数字やドットを入力
  fun inputNumber(digit: Char) {
    tokens.add(Token.Number("$digit".toDouble()))
  }

  // 数値文字列を入力（複数桁や小数点対応）
  fun inputNumberString(numberStr: String) {
    val number = numberStr.toDoubleOrNull()
    if (number != null) {
      tokens.add(Token.Number(number))
    }
  }

  // 演算子を入力
  fun inputOperator(op: Char) {
    if (tokens.lastOrNull() is Token.Operator) throw IllegalStateException("連続演算子")
    tokens.add(Token.Operator(op))
  }

  // バックスペース
  fun delete() {
    if (tokens.isNotEmpty()) tokens.removeLast()
  }

  // 全消去
  fun clear() {
    tokens.clear()
  }

  // 評価して結果を返す
  fun evaluate(): Double {
    val rpn = ShuntingYard(tokens.toList())
    return rpn.compute()
  }

  // 現在の式を文字列で取得
  fun asExpressionString(): String =
    tokens.joinToString("") {
      when (it) {
        is Token.Number   -> it.value.toString().removeSuffix(".0")
        is Token.Operator -> " ${it.op} "
      }
    }
}
