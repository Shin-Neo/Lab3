package com.example.calculator.model

import java.math.BigDecimal

enum class Operation(val symbol: String, val title: String) {
    ADD("+", "Addition"),
    SUB("−", "Subtraction"),
    MUL("×", "Multiplication"),
    DIV("÷", "Division"),
    MOD("%", "Modulo"),
    POW("^", "Power")
}

data class Calculation(
    val id: Long,
    val numberA: Double,
    val numberB: Double,
    val operation: Operation,
    val result: Double,
    val timestamp: Long
) {
    val expression: String
        get() = "${numberA.pretty()} ${operation.symbol} ${numberB.pretty()}"
}

// Chỉ định dạng khi hiển thị
fun Double.pretty(): String =
    BigDecimal.valueOf(this).stripTrailingZeros().toPlainString()