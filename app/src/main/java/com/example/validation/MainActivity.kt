package com.example.validation

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etWeight = findViewById<EditText>(R.id.etWeight)
        val etHeight = findViewById<EditText>(R.id.etHeight)
        val btnCalculate = findViewById<Button>(R.id.btnCalculate)
        val tvResult = findViewById<TextView>(R.id.tvResult)

        btnCalculate.setOnClickListener {
            val weight = etWeight.text.toString().toDoubleOrNull()
            val height = etHeight.text.toString().toDoubleOrNull()

            if (weight == null || height == null || height == 0.0) {
                Toast.makeText(this, "Please enter valid weight and height", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // BMI formula: weight (kg) / (height (m))^2
            val bmi = weight / (height * height)
            val bmiText = String.format("%.2f", bmi)

            val category = when {
                bmi < 18.5 -> "Underweight"
                bmi in 18.5..24.9 -> "Normal weight"
                bmi in 25.0..29.9 -> "Overweight"
                else -> "Obese"
            }

            tvResult.text = "BMI: $bmiText\nCategory: $category"
        }
    }
}