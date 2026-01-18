package com.example.multitoolbd

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class CounterActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_counter)



        val tvCounter = findViewById<TextView>(R.id.tvCounter)

        val btnPlus = findViewById<Button>(R.id.btnPlus)
        btnPlus.setOnClickListener {
            val currentCount = tvCounter.text.toString().toInt()
            tvCounter.text = (currentCount + 1).toString()}

        val btnMinus = findViewById<Button>(R.id.btnMinus)
        btnMinus.setOnClickListener {
            val currentCount = tvCounter.text.toString().toInt()
            if (currentCount > 0) {
                tvCounter.text = (currentCount - 1).toString()
            }
            val resetButton = findViewById<Button>(R.id.btnReset)
            resetButton.setOnClickListener {
                tvCounter.text = "0"
            }
        }


    }
}