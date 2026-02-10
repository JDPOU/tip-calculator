package com.example.tipcalculator

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // 1. FIND THE VIEWS
        // We look for the IDs you defined in your XML file
        val etBaseAmount = findViewById<EditText>(R.id.etBaseAmount)
        val btnCalculate = findViewById<Button>(R.id.btnCalculate)
        val tvResult = findViewById<TextView>(R.id.tvResult)

        // 2. SET THE CLICK LISTENER
        // This waits for the user to tap the button
        btnCalculate.setOnClickListener {

            // Get the text from the input box
            val billString = etBaseAmount.text.toString()

            if (billString.isNotEmpty()) {
                // Convert text to a decimal number (Double)
                val billAmount = billString.toDouble()

                // Calculate 15%
                val tipAmount = billAmount * 0.15
                val totalAmount = billAmount + tipAmount

                // Update the result text
                // "%.2f" formats it to show exactly 2 decimal places (e.g., $4.50)
                tvResult.text = "Tip: $%.2f\nTotal: $%.2f".format(tipAmount, totalAmount)
            } else {
                tvResult.text = "Please enter amount"
            }
        }
    }
}