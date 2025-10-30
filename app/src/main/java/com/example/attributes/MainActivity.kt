package com.example.attributes

import android.graphics.Color
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText

class MainActivity : AppCompatActivity() {

    private lateinit var editText: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        editText = findViewById(R.id.editText)

        setupTextColorButtons()

        setupTextSizeButtons()

        setupBackgroundButtons()
    }

    private fun setupTextColorButtons() {
        val buttonBlackText: Button = findViewById(R.id.buttonVephum)
        buttonBlackText.setOnClickListener {
            editText.setTextColor(Color.BLACK)
        }

        val buttonRedText: Button = findViewById(R.id.buttonTexct)
        buttonRedText.setOnClickListener {
            editText.setTextColor(Color.RED)
        }
    }

    private fun setupTextSizeButtons() {
        val buttonSmallText: Button = findViewById(R.id.buttonPachlim)
        buttonSmallText.setOnClickListener {
            editText.textSize = 8f
        }

        val buttonLargeText: Button = findViewById(R.id.buttonPasmedEsp)
        buttonLargeText.setOnClickListener {
            editText.textSize = 24f
        }
    }

    private fun setupBackgroundButtons() {
        val buttonWhiteBg: Button = findViewById(R.id.buttonPasmed2esp)
        buttonWhiteBg.setOnClickListener {
            editText.setBackgroundColor(Color.WHITE)
        }


        val buttonYellowBg: Button = findViewById(R.id.buttonBenemBon)
        buttonYellowBg.setOnClickListener {
            editText.setBackgroundColor(Color.YELLOW)
        }
    }
}