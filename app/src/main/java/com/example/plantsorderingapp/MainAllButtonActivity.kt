package com.example.plantsorderingapp

import android.os.Bundle
import android.widget.ImageView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import android.content.Intent
import android.widget.Toast

class MainAllButtonActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main_all_button)

        // Find the image
        val moneyplant = findViewById<ImageView>(R.id.moneyplant)

        // Set click listener
        moneyplant.setOnClickListener {
            val intent = Intent(this, productviewActivity::class.java)
            startActivity(intent)
        }
        }
    }
