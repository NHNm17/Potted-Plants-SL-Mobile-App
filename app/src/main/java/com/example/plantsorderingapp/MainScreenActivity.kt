package com.example.plantsorderingapp
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.content.Intent
import android.widget.ImageView


class MainScreenActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main_screen)
        // all button
        val btnAll = findViewById<Button>(R.id.btnAll)
        btnAll.setOnClickListener {
            val intent = Intent(this, MainAllButtonActivity::class.java)
            startActivity(intent)
        }
        //user profile
        val profileImage: ImageView = findViewById(R.id.profile)
        profileImage.setOnClickListener {
            val intent = Intent(this, ProfileActivity::class.java)
            startActivity(intent) // Navigate to ProfileActivity
        }

    }
}