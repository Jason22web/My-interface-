package com.example.componentsactivity

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.ComponentActivity

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val textView = findViewById<TextView>(R.id.txtVariables)
        val button = findViewById<Button>(R.id.btnShow)

        button.setOnClickListener {

            //Variables declaration

            val name: String = "John"
            val num1: Int = 145
            val num2: Int = 245
            val sum: Int = num1 + num2
            val age: Int = 20
            val height: Double = 5.7
            val isStudent: Boolean = true
            val grade: Char = 'A'
            val result = """
                Name: $name
                Age: $age
                Height: $height
                Student: $isStudent
                Grade: $grade
             """.trimIndent()

            textView.text = result

        }
    }
}
