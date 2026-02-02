package com.example.calculator

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var tvDisplay: TextView
    private var lastNumeric: Boolean = false
    private var stateError: Boolean = false
    private var lastDot: Boolean = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        tvDisplay = findViewById(R.id.tvDisplay)
        
        // Find all buttons and set click listeners
        // For a basic setup, you can manually link each button or use a loop
        setupButtonListeners()
    }

    private fun setupButtonListeners() {
        val buttons = listOf(
            "0", "1", "2", "3", "4", "5", "6", "7", "8", "9",
            "+", "-", "*", "/", "C", "Del", ".", "="
        )

        // Find buttons by their text for simplicity in this example
        // In a real app, use ViewBinding and IDs
    }

    fun onDigit(view: android.view.View) {
        if (stateError) {
            tvDisplay.text = (view as Button).text
            stateError = false
        } else {
            tvDisplay.append((view as Button).text)
        }
        lastNumeric = true
    }

    fun onClear(view: android.view.View) {
        this.tvDisplay.text = ""
        lastNumeric = false
        stateError = false
        lastDot = false
    }

    fun onOperator(view: android.view.View) {
        if (lastNumeric && !stateError) {
            tvDisplay.append((view as Button).text)
            lastNumeric = false
            lastDot = false 
        }
    }

    fun onEqual(view: android.view.View) {
        if (lastNumeric && !stateError) {
            val text = tvDisplay.text.toString()
            // Using a basic logic or an expression evaluator library like exp4j
            // For simple logic: 
            try {
                // Calculation logic here
            } catch (ex: Exception) {
                tvDisplay.text = "Error"
                stateError = true
                lastNumeric = false
            }
        }
    }
}