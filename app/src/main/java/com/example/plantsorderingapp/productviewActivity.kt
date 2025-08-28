package com.example.plantsorderingapp

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.content.Intent
import android.widget.Button
import android.widget.ImageView

class productviewActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_productview)


        val cart = findViewById<ImageView>(R.id.cart)
        val btnBuyNow = findViewById<Button>(R.id.btnBuyNow)


        cart.setOnClickListener {
            val intent = Intent(this, MyCartActivity::class.java)
            startActivity(intent)
        }
        btnBuyNow.setOnClickListener {
            val intent = Intent(this, OrderSummury::class.java)
            startActivity(intent)
        }
        }
    }
