package com.example.plantsorderingapp

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.RadioButton
import android.widget.RadioGroup
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class CardDetailsActivity : AppCompatActivity() {
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_card_details)

        val btnPayNow: Button = findViewById(R.id.paynowBtn)

        btnPayNow.setOnClickListener{
            val intent = Intent(this, PaymentSuccess::class.java)
            startActivity(intent)
            finish()
        }



    }
}