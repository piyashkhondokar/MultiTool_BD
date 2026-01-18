package com.example.multitoolbd

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class CalculatorActivity : AppCompatActivity() {

    private lateinit var tvResult: TextView
    private lateinit var tvFormula: TextView

    private var firstNumber = ""
    private var secondNumber = ""
    private var operator = ""
    private var isSecond = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_calculator)

        tvResult = findViewById(R.id.tvResult)
        tvFormula = findViewById(R.id.tvFormula)

        // Number buttons
        setNumber(R.id.btn0, "0")
        setNumber(R.id.btn1, "1")
        setNumber(R.id.btn2, "2")
        setNumber(R.id.btn3, "3")
        setNumber(R.id.btn4, "4")
        setNumber(R.id.btn5, "5")
        setNumber(R.id.btn6, "6")
        setNumber(R.id.btn7, "7")
        setNumber(R.id.btn8, "8")
        setNumber(R.id.btn9, "9")
        setNumber(R.id.btnDot, ".")

        // Operator buttons
        setOperator(R.id.btnPlus, "+")
        setOperator(R.id.btnMinus, "-")
        setOperator(R.id.btnMultiply, "*")
        setOperator(R.id.btnDivide, "/")

        // Clear button
        findViewById<Button>(R.id.btnClear).setOnClickListener {
            clearAll()
        }

        // Delete button
        findViewById<Button>(R.id.btnDelete).setOnClickListener {
            deleteLast()
        }

        // Equal button
        findViewById<Button>(R.id.btnEqual).setOnClickListener {
            if (firstNumber.isNotEmpty() && secondNumber.isNotEmpty() && operator.isNotEmpty()) {
                calculate()
            }
        }
    }

    private fun setNumber(id: Int, value: String) {
        findViewById<Button>(id).setOnClickListener {
            if (!isSecond) {
                firstNumber += value
                tvResult.text = firstNumber
                tvFormula.text = firstNumber
            } else {
                secondNumber += value
                tvResult.text = secondNumber
                tvFormula.text = "$firstNumber $operator $secondNumber"
            }
        }
    }

    private fun setOperator(id: Int, op: String) {
        findViewById<Button>(id).setOnClickListener {
            if (firstNumber.isNotEmpty()) {
                operator = op
                isSecond = true
                tvFormula.text = "$firstNumber $operator"
            }
        }
    }

    private fun clearAll() {
        firstNumber = ""
        secondNumber = ""
        operator = ""
        isSecond = false
        tvResult.text = "0"
        tvFormula.text = ""
    }

    private fun deleteLast() {
        if (!isSecond) {
            if (firstNumber.isNotEmpty()) {
                firstNumber = firstNumber.dropLast(1)
                tvResult.text = if (firstNumber.isEmpty()) "0" else firstNumber
                tvFormula.text = firstNumber
            }
        } else {
            if (secondNumber.isNotEmpty()) {
                secondNumber = secondNumber.dropLast(1)
                tvResult.text = if (secondNumber.isEmpty()) "0" else secondNumber
                tvFormula.text = "$firstNumber $operator $secondNumber"
            } else {
                // Remove operator and go back to first number
                operator = ""
                isSecond = false
                tvResult.text = firstNumber
                tvFormula.text = firstNumber
            }
        }
    }

    private fun calculate() {
        try {
            val a = firstNumber.toDouble()
            val b = secondNumber.toDouble()

            val result = when (operator) {
                "+" -> a + b
                "-" -> a - b
                "*" -> a * b
                "/" -> if (b != 0.0) a / b else Double.NaN
                else -> 0.0
            }

            if (result.isNaN()) {
                tvResult.text = "Error"
                tvFormula.text = ""
                firstNumber = ""
            } else {
                val finalResult = if (result % 1 == 0.0) result.toLong().toString() else result.toString()
                tvResult.text = finalResult
                tvFormula.text = "$firstNumber $operator $secondNumber ="
                firstNumber = finalResult
            }
            
            secondNumber = ""
            operator = ""
            isSecond = false
        } catch (e: Exception) {
            tvResult.text = "Error"
            clearAll()
        }
    }
}
