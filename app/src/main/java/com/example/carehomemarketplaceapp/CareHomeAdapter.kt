package com.example.carehomemarketplaceapp

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.carehomemarketplaceapp.data.CareHomeResponse

class CareHomeAdapter(
    private var careHomes: List<CareHomeResponse>,
    private val onEnquireClick: (CareHomeResponse) -> Unit
) : RecyclerView.Adapter<CareHomeAdapter.CareHomeViewHolder>() {

    // Custom ViewHolder to hold references to your layout elements
    class CareHomeViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val nameText: TextView = itemView.findViewById(R.id.homeNameText)
        val locationText: TextView = itemView.findViewById(R.id.homeLocationText)
        val roomsText: TextView = itemView.findViewById(R.id.roomRatioText)
        val priceText: TextView = itemView.findViewById(R.id.priceText)
        val careTypeBadge: TextView = itemView.findViewById(R.id.careTypeText)
        val imageView: ImageView = itemView.findViewById(R.id.careHomeImageView)
        val enquireButton: View = itemView.findViewById(R.id.enquireButton) // Adjust ID to match your button
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CareHomeViewHolder {
        // Inflate your custom layout item card (e.g., item_care_home.xml)
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_care_home, parent, false)
        return CareHomeViewHolder(view)
    }

    override fun getItemCount(): Int = careHomes.size

    // This updates the data list when the API backend finishes loading
    fun submitList(newList: List<CareHomeResponse>) {
        this.careHomes = newList
        notifyDataSetChanged()
    }

    // --- STEP 4 LIVES RIGHT HERE ---
    override fun onBindViewHolder(holder: CareHomeViewHolder, position: Int) {
        val currentHome = careHomes[position]

        // 1. Bind structural text attributes
        holder.nameText.text = currentHome.name
        holder.locationText.text = currentHome.location
        holder.roomsText.text = "${currentHome.availableRooms} of ${currentHome.totalRooms} rooms"
        holder.priceText.text = "£${currentHome.pricePerWeek}/week"
        holder.careTypeBadge.text = currentHome.careType

        // 2. GLIDE IMAGE INTEGRATION
        Glide.with(holder.itemView.context)
            .load(currentHome.imageUrl)
            .placeholder(R.mipmap.ic_launcher) // Built-in temporary image while loading
            .error(R.mipmap.ic_launcher)       // Fallback icon if the link is broken
            .centerCrop()                      // Crops into your card dimensions cleanly
            .into(holder.imageView)            // Injects it directly into your layout image container

        // 3. Handle Enquire click action
        holder.enquireButton.setOnClickListener {
            onEnquireClick(currentHome)
        }
    }
}