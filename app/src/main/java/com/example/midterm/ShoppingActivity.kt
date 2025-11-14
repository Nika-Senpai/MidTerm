package com.example.midterm
import android.content.Intent
import android.graphics.Paint
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ShoppingActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_shopping)


        val btnAdd = findViewById<Button>(R.id.btnAddToCart)
        val priceText = findViewById<TextView>(R.id.newPrice)

        btnAdd.setOnClickListener {
            val cleanPrice = priceText.text.toString().replace("$", "").trim()
            val intent = Intent(this, MyCartActivity::class.java)
            intent.putExtra("price", cleanPrice)
            startActivity(intent)
        }

    }
}

