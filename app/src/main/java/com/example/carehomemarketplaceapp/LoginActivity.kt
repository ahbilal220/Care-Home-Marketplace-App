package com.example.carehomemarketplaceapp

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import com.example.carehomemarketplaceapp.databinding.ActivityLoginBinding

class LoginActivity : AppCompatActivity() {
    private lateinit var binding: ActivityLoginBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Inflate the view hierarchy via ViewBinding
        binding = ActivityLoginBinding.inflate(layoutInflater)

        // Pass the root view directly. If the type mismatch persists due to older build configurations,
        // explicitly casting it as a basic android.view.View safely resolves the compilation ambiguity.
        setContentView(binding.root as View)

        binding.signInButton.setOnClickListener {
            val email = binding.emailEditText.text.toString().trim().lowercase()

            when (email) {
                "admin@marketplace.com" -> {
                    startActivity(Intent(this, AdminDashboardActivity::class.java))
                    finish()
                }
                "provider@greenwood.com" -> {
                    startActivity(Intent(this, ProviderDashboardActivity::class.java))
                    finish()
                }
                "user@email.com" -> {
                    startActivity(Intent(this, PublicDashboardActivity::class.java))
                    finish()
                }
                else -> {
                    binding.errorTextView.visibility = View.VISIBLE
                    binding.errorTextView.text = "Invalid credentials. Try:\nadmin@marketplace.com\nprovider@greenwood.com\nuser@email.com"
                }
            }
        }
    }
}