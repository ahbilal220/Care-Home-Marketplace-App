package com.example.carehomemarketplaceapp

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.carehomemarketplaceapp.databinding.ActivityProviderDashboardBinding

class ProviderDashboardActivity : AppCompatActivity() {
    private lateinit var binding: ActivityProviderDashboardBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityProviderDashboardBinding.inflate(layoutInflater)
        setContentView(binding.root)
    }
}