package com.example.guicomponents

import android.graphics.Color
import android.graphics.Typeface
import android.os.Bundle
import android.widget.Button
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

        val btnfont : Button = findViewById(R.id.btnFont)
        val btncol : Button = findViewById(R.id.btnColor)
        val btntoast:Button = findViewById(R.id.btnToast)
        val textView: TextView= findViewById(R.id.textView)
        btnfont.setOnClickListener {
            textView.setTypeface(null, Typeface.BOLD)
        }

        // Change Text Color
        btncol.setOnClickListener {
            textView.setTextColor(Color.RED)
        }

        // Display Toast Message
        btntoast.setOnClickListener {
            Toast.makeText(this, "Button Pressed!", Toast.LENGTH_SHORT).show()
        }
    }
}