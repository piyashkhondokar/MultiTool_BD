package com.example.multitoolbd

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import java.util.Locale

class WeightToPriceActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_weight_to_price)
        
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val etPricePerKg = findViewById<EditText>(R.id.etPricePerKg)
        val etWeight = findViewById<EditText>(R.id.etWeight)
        val btnCalculate = findViewById<Button>(R.id.btnCalculate)
        val tvTotalPrice = findViewById<TextView>(R.id.tvTotalPrice)

        btnCalculate.setOnClickListener {
            val priceStr = etPricePerKg.text.toString()
            val weightStr = etWeight.text.toString()

            if (priceStr.isNotEmpty() && weightStr.isNotEmpty()) {
                try {
                    val pricePerKg = priceStr.toDouble()
                    val weightInGrams = weightStr.toDouble()


                    val totalPrice = (pricePerKg / 1000) * weightInGrams

                    tvTotalPrice.text = String.format(Locale.getDefault(), "৳ %.2f", totalPrice)
                } catch (e: Exception) {
                    Toast.makeText(this, "Invalid Input", Toast.LENGTH_SHORT).show()
                }
            } else {
                Toast.makeText(this, "Please enter both values", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
