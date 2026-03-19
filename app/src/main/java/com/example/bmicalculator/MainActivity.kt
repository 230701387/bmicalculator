package com.example.bmicalculator

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        // Edge-to-edge
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // UI elements
        val weightInput = findViewById<EditText>(R.id.editWeight)
        val heightInput = findViewById<EditText>(R.id.editHeight)
        val button = findViewById<Button>(R.id.btnCalculate)
        val resultText = findViewById<TextView>(R.id.textResult)

        button.setOnClickListener {
            val weightStr = weightInput.text.toString()
            val heightStr = heightInput.text.toString()

            if (weightStr.isNotEmpty() && heightStr.isNotEmpty()) {

                val weight = weightStr.toDouble()
                val heightCm = heightStr.toDouble()

                if (heightCm > 0) {
                    val height = heightCm / 100   // convert cm → meters
                    val bmi = weight / (height * height)

                    val category = when {
                        bmi < 18.5 -> "Underweight"
                        bmi < 24.9 -> "Normal"
                        bmi < 29.9 -> "Overweight"
                        else -> "Obese"
                    }

                    resultText.text = "BMI: %.2f\nCategory: %s".format(bmi, category)
                } else {
                    resultText.text = "Height must be > 0"
                }

            } else {
                resultText.text = "Enter all values"
            }
        }
    }
}