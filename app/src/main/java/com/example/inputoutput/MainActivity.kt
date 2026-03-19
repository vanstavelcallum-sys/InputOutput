package com.example.inputoutput

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        //button for usr interface id
        val clickMeButton = findViewById<Button>(R.id.clickMeButton)

        //the name entry display for user
        val nameDisplay = findViewById<TextView>(R.id.nameDisplay)

        //hello world display
        val helloWorldDisplay = findViewById<EditText>(R.id.helloWorldDisplay)

        val zuluSwitch = findViewById<android.widget.Switch>(R.id.zuluSwitch)

        //make the button work
        clickMeButton.setOnClickListener {
            val name = helloWorldDisplay.text.toString()
            if (name.isNotBlank()) {
                val greeting: String
                if (zuluSwitch.isChecked) {
                    greeting = "Sawubona, $name!"
                } else if (name == "John Daddy" || name == "Johnathan Papi") {
                    greeting = "Wassup, $name!"
                } else {
                    greeting = "Greetings, $name!"
                }

                nameDisplay.text = greeting
                Toast.makeText(this@MainActivity,
                    getString(R.string.button_clicked_toast, greeting), Toast.LENGTH_LONG).show()
            }
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}
