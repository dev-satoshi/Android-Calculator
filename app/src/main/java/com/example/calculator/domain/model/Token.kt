package com.example.calculator.domain.model

sealed interface Token {
  data class Number(val value: Double): Token
  data class Operator(val op: Char): Token
}
