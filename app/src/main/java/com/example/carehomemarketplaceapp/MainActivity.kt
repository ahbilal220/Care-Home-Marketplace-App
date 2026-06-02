package com.example.carehomemarketplaceapp

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Routes the application launch sequence directly to your Login screen
        val intent = Intent(this, LoginActivity::class.java)
        startActivity(intent)

        // Destroys MainActivity so pressing back from Login doesn't return here
        finish()
    }
}