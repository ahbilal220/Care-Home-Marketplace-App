package com.example.carehomemarketplaceapp

import android.os.Bundle
import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.carehomemarketplaceapp.data.CareHomeResponse
import com.example.carehomemarketplaceapp.data.NetworkClient
import com.example.carehomemarketplaceapp.databinding.ActivityPublicDashboardBinding
import com.example.carehomemarketplaceapp.databinding.ItemCareHomeBinding
import kotlinx.coroutines.launch

class PublicDashboardActivity : AppCompatActivity() {
    private lateinit var binding: ActivityPublicDashboardBinding
    private lateinit var adapter: PublicHomeAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityPublicDashboardBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Initialize empty adapter and attach to your RecyclerView
        // 1. Update your instantiation line inside your onCreate method:
        adapter = PublicHomeAdapter(emptyList()) { selectedHome ->
            showEnquiryDialog(selectedHome)
        }
        binding.marketplaceRecyclerView.adapter = adapter
        binding.marketplaceRecyclerView.layoutManager = LinearLayoutManager(this)
        binding.marketplaceRecyclerView.adapter = adapter

        // Fire off the API background request using coroutines
        fetchCareHomesData()
    }
    // 2. Add this helper execution function below your onCreate method:
    private fun showEnquiryDialog(careHome: CareHomeResponse) {
        val builder = androidx.appcompat.app.AlertDialog.Builder(this)
        builder.setTitle("Enquire about ${careHome.name}")

        // A fast programmatic input box to write custom inquiry text
        val inputField = android.widget.EditText(this).apply {
            hint = "Type your message regarding availability or pricing..."
            setPadding(48, 32, 48, 32)
        }
        builder.setView(inputField)

        builder.setPositiveButton("Send") { dialog, _ ->
            val messageText = inputField.text.toString().trim()
            if (messageText.isNotEmpty()) {
                sendEnquiryToBackend(careHome.id, messageText)
            } else {
                Toast.makeText(this, "Message content cannot be blank", Toast.LENGTH_SHORT).show()
            }
            dialog.dismiss()
        }
        builder.setNegativeButton("Cancel") { dialog, _ -> dialog.cancel() }
        builder.show()
    }

    private fun sendEnquiryToBackend(careHomeId: Int, message: String) {
        lifecycleScope.launch {
            try {
                val enquiryPayload = com.example.carehomemarketplaceapp.data.EnquiryCreate(
                    careHomeId = careHomeId,
                    message = message
                )

                // Send the payload over our network interface mapping
                val response = NetworkClient.apiService.sendEnquiry(enquiryPayload)

                Toast.makeText(this@PublicDashboardActivity, "Enquiry submitted successfully! ID: ${response.id}", Toast.LENGTH_LONG).show()
            } catch (e: Exception) {
                e.printStackTrace()
                Toast.makeText(this@PublicDashboardActivity, "Failed to send enquiry. Try again.", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun fetchCareHomesData() {
        lifecycleScope.launch {
            try {
                // Request live approved data strings from your FastAPI instance
                val liveHomesList = NetworkClient.apiService.getApprovedCareHomes()

                // Refresh the adapter dataset
                adapter.updateItems(liveHomesList)

                // Dynamically update the homes counter text element
                binding.homesCountText.text = "${liveHomesList.size} homes found"

            } catch (e: Exception) {
                e.printStackTrace()
                Toast.makeText(
                    this@PublicDashboardActivity,
                    "Failed to sync with backend server",
                    Toast.LENGTH_SHORT
                ).show()
                binding.homesCountText.text = "0 homes found (Offline)"
            }
        }
    }

    // --- Dynamic RecyclerView Adapter Interface ---
    // Update the signature class definition to take an explicit lambda action:
    class PublicHomeAdapter(
        private var items: List<CareHomeResponse>,
        private val onEnquireClicked: (CareHomeResponse) -> Unit
    ) : RecyclerView.Adapter<PublicHomeAdapter.ViewHolder>() {

        class ViewHolder(val b: ItemCareHomeBinding) : RecyclerView.ViewHolder(b.root)

        override fun onCreateViewHolder(p: ViewGroup, t: Int) =
            ViewHolder(ItemCareHomeBinding.inflate(LayoutInflater.from(p.context), p, false))

        override fun getItemCount() = items.size

        fun updateItems(newItems: List<CareHomeResponse>) {
            this.items = newItems
            notifyDataSetChanged()
        }

        override fun onBindViewHolder(holder: ViewHolder, pos: Int) {
            val item = items[pos]

            // (Keep your existing data text binding and Glide configurations here...)
            holder.b.homeNameText.text = item.name
            holder.b.homeLocationText.text = item.location
            holder.b.homeDescriptionText.text = item.description
            holder.b.roomRatioText.text = "${item.availableRooms} of ${item.totalRooms}"
            holder.b.priceText.text = "£${item.pricePerWeek}/week"
            holder.b.careTypeText.text = item.careType

            Glide.with(holder.itemView.context)
                .load(item.imageUrl)
                .centerCrop()
                .into(holder.b.careHomeImageView)

            // Trigger your click callback parameter
            holder.b.enquireButton.setOnClickListener {
                onEnquireClicked(item)
            }
        }
    }
}