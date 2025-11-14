package com.example.midterm
import android.annotation.SuppressLint
import android.content.Intent
import android.graphics.Paint
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MyCartActivity : AppCompatActivity() {

    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_mycart)

        val totalPrice = findViewById<TextView>(R.id.total)
        val totalPrice2 = findViewById<TextView>(R.id.totalPrice)

        val price = intent.getStringExtra("price") ?: "0"
        totalPrice.text = price + "$"

        val total = price.toInt()
        totalPrice2.text = "Total: ${total}$"
    }
}
