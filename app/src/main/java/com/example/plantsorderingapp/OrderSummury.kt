package com.example.plantsorderingapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.RadioButton
import android.widget.RadioGroup
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class OrderSummury : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_order_summury)

        val radioGroup: RadioGroup = findViewById(R.id.paymentMethodGroup)
        val rbOnlineTransfer: RadioButton = findViewById(R.id.rbOnlineTransfer)
        val btnBuyNow = findViewById<Button>(R.id.btnBuyNow)

        // Handle RadioButton selection
        radioGroup.setOnCheckedChangeListener { _, checkedId ->
            if (checkedId == rbOnlineTransfer.id) {
                // Navigate to Add Card Details Page
                val intent = Intent(this, CardDetailsActivity::class.java)
                startActivity(intent)
            }
        }
        btnBuyNow.setOnClickListener {
            val intent = Intent(this, ThankYouActivity::class.java)
            startActivity(intent)
        }
    }
}