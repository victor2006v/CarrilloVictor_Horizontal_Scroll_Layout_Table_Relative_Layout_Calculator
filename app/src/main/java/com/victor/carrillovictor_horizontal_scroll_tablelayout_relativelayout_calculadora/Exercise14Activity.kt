package com.victor.carrillovictor_horizontal_scroll_tablelayout_relativelayout_calculadora

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class Exercise14Activity : AppCompatActivity() {

    // Variables to hold our calculation data
    private lateinit var tvDisplay: TextView
    private var firstOperand: Double = 0.0
    private var operator: String = ""
    private var isNewOperation: Boolean = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_ex14)

        // Link the screen
        tvDisplay = findViewById(R.id.tvDisplay)

        //Setup Number Buttons
        val numberButtons = listOf(
            R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3, R.id.btn4,
            R.id.btn5, R.id.btn6, R.id.btn7, R.id.btn8, R.id.btn9
        )

        for (id in numberButtons) {
            findViewById<Button>(id).setOnClickListener { view ->
                val button = view as Button
                onNumberClick(button.text.toString())
            }
        }

        //Setup Operator Buttons
        findViewById<Button>(R.id.btnAdd).setOnClickListener { onOperatorClick("+") }
        findViewById<Button>(R.id.btnSubtract).setOnClickListener { onOperatorClick("-") }
        findViewById<Button>(R.id.btnMultiply).setOnClickListener { onOperatorClick("*") }
        findViewById<Button>(R.id.btnDivide).setOnClickListener { onOperatorClick("/") }

        //Setup Clear Button (C)
        findViewById<Button>(R.id.btnClear).setOnClickListener {
            tvDisplay.text = "0"
            firstOperand = 0.0
            operator = ""
            isNewOperation = true
        }

        //Setup Equals Button (=)
        findViewById<Button>(R.id.btnEquals).setOnClickListener {
            onEqualsClick()
        }
    }

    // Function to handle typing numbers
    private fun onNumberClick(number: String) {
        if (isNewOperation) {
            tvDisplay.text = number
            isNewOperation = false
        } else {
            // Avoid multiple zeros if display is "0"
            if (tvDisplay.text.toString() == "0") {
                tvDisplay.text = number
            } else {
                tvDisplay.append(number)
            }
        }
    }

    // Function to handle pressing +, -, *, /
    private fun onOperatorClick(op: String) {
        // NEW: If we already have an operator and the user just typed a number,
        // calculate the intermediate result before moving on!
        if (operator.isNotEmpty() && !isNewOperation) {
            onEqualsClick()
        }

        firstOperand = tvDisplay.text.toString().toDoubleOrNull() ?: 0.0
        operator = op
        isNewOperation = true // Next number typed should clear the screen
    }

    // Function to calculate the result
    private fun onEqualsClick() {
        val secondOperand = tvDisplay.text.toString().toDoubleOrNull() ?: 0.0
        var result = 0.0

        when (operator) {
            "+" -> result = firstOperand + secondOperand
            "-" -> result = firstOperand - secondOperand
            "*" -> result = firstOperand * secondOperand
            "/" -> if (secondOperand != 0.0) result = firstOperand / secondOperand // Prevent crashing from dividing by zero
        }

        // If the result is a whole number (like 5.0), just show "5"
        if (result % 1 == 0.0) {
            tvDisplay.text = result.toInt().toString()
        } else {
            tvDisplay.text = result.toString()
        }

        isNewOperation = true // Ready for a new calculation
    }
}
