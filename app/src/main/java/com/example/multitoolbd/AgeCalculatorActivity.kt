package com.example.multitoolbd

import android.app.DatePickerDialog
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import java.text.SimpleDateFormat
import java.util.*

class AgeCalculatorActivity : AppCompatActivity() {

    private lateinit var tvDob: TextView
    private lateinit var tvTodayDate: TextView
    private lateinit var tvYears: TextView
    private lateinit var tvMonths: TextView
    private lateinit var tvDays: TextView

    private var birthDate: Calendar = Calendar.getInstance()
    private var todayDate: Calendar = Calendar.getInstance()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_age_calculator)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Initialize Views
        tvDob = findViewById(R.id.tvDob)
        tvTodayDate = findViewById(R.id.tvTodayDate)
        tvYears = findViewById(R.id.tvYears)
        tvMonths = findViewById(R.id.tvMonths)
        tvDays = findViewById(R.id.tvDays)
        val btnCalculate = findViewById<Button>(R.id.btnCalculateAge)

        // Set Default Today's Date
        updateLabel(tvTodayDate, todayDate)

        // Date Picker for DOB
        tvDob.setOnClickListener {
            showDatePicker(birthDate) {
                updateLabel(tvDob, birthDate)
            }
        }

        // Date Picker for Today's Date
        tvTodayDate.setOnClickListener {
            showDatePicker(todayDate) {
                updateLabel(tvTodayDate, todayDate)
            }
        }

        btnCalculate.setOnClickListener {
            calculateAge()
        }
    }

    private fun showDatePicker(calendar: Calendar, onDateSet: () -> Unit) {
        val datePickerDialog = DatePickerDialog(
            this,
            { _, year, month, dayOfMonth ->
                calendar.set(Calendar.YEAR, year)
                calendar.set(Calendar.MONTH, month)
                calendar.set(Calendar.DAY_OF_MONTH, dayOfMonth)
                onDateSet()
            },
            calendar.get(Calendar.YEAR),
            calendar.get(Calendar.MONTH),
            calendar.get(Calendar.DAY_OF_MONTH)
        )
        datePickerDialog.show()
    }

    private fun updateLabel(textView: TextView, calendar: Calendar) {
        val myFormat = "dd/MM/yyyy"
        val sdf = SimpleDateFormat(myFormat, Locale.getDefault())
        textView.text = sdf.format(calendar.time)
    }

    private fun calculateAge() {
        if (tvDob.text == "DD/MM/YYYY") {
            Toast.makeText(this, "Please select Date of Birth", Toast.LENGTH_SHORT).show()
            return
        }

        if (birthDate.after(todayDate)) {
            Toast.makeText(this, "Birth date cannot be in the future", Toast.LENGTH_SHORT).show()
            return
        }

        var years = todayDate.get(Calendar.YEAR) - birthDate.get(Calendar.YEAR)
        var months = todayDate.get(Calendar.MONTH) - birthDate.get(Calendar.MONTH)
        var days = todayDate.get(Calendar.DAY_OF_MONTH) - birthDate.get(Calendar.DAY_OF_MONTH)

        if (days < 0) {
            months--
            val lastMonth = todayDate.clone() as Calendar
            lastMonth.add(Calendar.MONTH, -1)
            days += lastMonth.getActualMaximum(Calendar.DAY_OF_MONTH)
        }

        if (months < 0) {
            years--
            months += 12
        }

        tvYears.text = years.toString()
        tvMonths.text = months.toString()
        tvDays.text = days.toString()
    }
}
