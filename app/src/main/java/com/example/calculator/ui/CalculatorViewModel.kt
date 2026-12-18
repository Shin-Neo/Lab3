package com.example.calculator.ui

import androidx.compose.runtime.*
import androidx.lifecycle.ViewModel
import com.example.calculator.model.*
import kotlin.math.pow

class CalculatorViewModel : ViewModel() {
    private val _history = mutableStateListOf<Calculation>()
    val history: List<Calculation> get() = _history
    private var nextId = 1L

    var darkMode by mutableStateOf(false)
    var reuse by mutableStateOf<Calculation?>(null)
        private set

    fun calculate(textA: String, textB: String, op: Operation): Result<Double> {
        val a = textA.trim().toDoubleOrNull()
        val b = textB.trim().toDoubleOrNull()
        if (a == null || b == null || !a.isFinite() || !b.isFinite())
            return Result.failure(IllegalArgumentException("Vui lòng nhập số hợp lệ"))
        if ((op == Operation.DIV || op == Operation.MOD) && b == 0.0)
            return Result.failure(IllegalArgumentException("Không thể chia cho 0"))

        val value = when (op) {
            Operation.ADD -> a + b
            Operation.SUB -> a - b
            Operation.MUL -> a * b
            Operation.DIV -> a / b
            Operation.MOD -> a % b
            Operation.POW -> a.pow(b)
        }
        if (!value.isFinite())
            return Result.failure(IllegalArgumentException("Kết quả không hợp lệ"))

        _history.add(0, Calculation(nextId++, a, b, op, value, System.currentTimeMillis()))
        return Result.success(value)
    }

    fun find(id: Long) = _history.find { it.id == id }
    fun delete(id: Long) { _history.removeAll { it.id == id } }
    fun clear() = _history.clear()
    fun requestReuse(item: Calculation) { reuse = item }
    fun consumeReuse() { reuse = null }
}