package com.example.multitoolbd

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        setupButtons()
    }


    private fun setupButtons() {

        val weightToPriceButton = findViewById<Button>(R.id.WeighttoPrice)
            .openActivity(WeightToPriceActivity::class.java)


        val counterButton = findViewById<Button>(R.id.Counter)
            .openActivity(CounterActivity::class.java)
        val ageCalculatorButton = findViewById<Button>(R.id.AgeCalculator)
            .openActivity(AgeCalculatorActivity::class.java)
        val calculatorButton = findViewById<Button>(R.id.Calculator)
            .openActivity(CalculatorActivity::class.java)
        val cgpaCalculatorButton = findViewById<Button>(R.id.CGPACalculator)
            .openActivity(calculatorButton::class.java)
    }


    private fun Button.openActivity(activity: Class<*>) {
        setOnClickListener {
            startActivity(Intent(this@MainActivity, activity))
        }
    }
}
