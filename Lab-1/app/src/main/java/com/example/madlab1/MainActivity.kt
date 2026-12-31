package com.example.madlab1
import android.graphics.Color
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
class MainActivity : AppCompatActivity() {
    private lateinit var textView: TextView
    private var colorIndex = 0
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        textView = findViewById(R.id.textView)
        val btnColor = findViewById<Button>(R.id.btnChangeColor)
        btnColor.setOnClickListener {
            val colors = intArrayOf(
                Color.RED, Color.GREEN, Color.BLUE,
                Color.CYAN, Color.YELLOW, Color.MAGENTA
            )
            textView.setTextColor(colors[colorIndex % colors.size])
            colorIndex++
            Toast.makeText(this, "Color changed", Toast.LENGTH_SHORT).show()
        }
    }
}