package com.example.pamt2_app.ui.calculator

import android.annotation.SuppressLint
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class CalculatorViewModel : ViewModel() {

    var displayText by mutableStateOf("0")
        private set

    private var previousNumber: Double? = null
    private var operation: String = ""
    private var currentInput: String = "0"

    // function to handle number clicks
    fun onNumberClick(number: String) {
        if (currentInput == "0") {
            currentInput = number
        } else {
            currentInput += number
        }
        updateDisplay()
    }

    // function to handle operation clicks
    fun onOperationClick(op: String) {
        if (currentInput.isNotEmpty()) {
            previousNumber = currentInput.toDoubleOrNull()
            currentInput = "0"
            operation = op
            updateDisplay()
        }
    }

    // function to handle equals click
    fun onEqualsClick() {
        val prev = previousNumber
        val curr = currentInput.toDoubleOrNull()

        if (prev != null && curr != null && operation.isNotEmpty()) {
            val result = performCalculation(prev, curr, operation)
            currentInput = formatResult(result)
            previousNumber = null
            operation = ""
            updateDisplay()
        }
    }

    // function to handle clear click
    fun onClearClick() {
        currentInput = "0"
        previousNumber = null
        operation = ""
        displayText = "0"
    }

    // function to handle decimal click
    fun onDecimalClick() {
        if (!currentInput.contains(".")) {
            currentInput += "."
        }
        updateDisplay()
    }

    // function to update the display text
    private fun updateDisplay() {
        displayText = buildString {
            if (previousNumber != null && operation.isNotEmpty()) {
                append(formatResult(previousNumber!!))
                append(" ")
                append(operation)
                append(" ")
                append(currentInput)
            } else {
                append(currentInput)
            }
        }
    }

    // helper functions
    private fun performCalculation(prev: Double, current: Double, operation: String): Double {
        return when (operation) {
            "+" -> prev + current
            "-" -> prev - current
            "*" -> prev * current
            "/" -> if (current != 0.0) prev / current else 0.0
            else -> current
        }
    }

    // helper function to format the result
    @SuppressLint("DefaultLocale")
    private fun formatResult(result: Double): String {
        return if (result == result.toInt().toDouble()) {
            result.toInt().toString()
        } else {
            String.format("%.10f", result).trimEnd('0').trimEnd('.')
        }
    }
}
