package com.example.carehomemarketplaceapp

import android.os.Bundle
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.carehomemarketplaceapp.data.CareHome
import com.example.carehomemarketplaceapp.databinding.ActivityAdminDashboardBinding
import com.example.carehomemarketplaceapp.databinding.ItemPendingApprovalBinding

class AdminDashboardActivity : AppCompatActivity() {
    private lateinit var binding: ActivityAdminDashboardBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAdminDashboardBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val pendingRequests = listOf(
            CareHome("1", "Riverside Gardens", "Harmony Care Group", "Bristol, BS1 2NE", submissionDate = "15 Feb 2026", careType = "New Listing"),
            CareHome("2", "Oakwood Manor", "Premier Care Homes", "Manchester, M1 5GD", submissionDate = "14 Feb 2026", careType = "Update"),
            CareHome("3", "Sunset Lodge", "Golden Years Ltd", "Birmingham, B2 4BJ", submissionDate = "13 Feb 2026", careType = "New Listing")
        )

        binding.adminRecyclerView.layoutManager = LinearLayoutManager(this)
        binding.adminRecyclerView.adapter = AdminApprovalAdapter(pendingRequests)
    }

    class AdminApprovalAdapter(private val items: List<CareHome>) : RecyclerView.Adapter<AdminApprovalAdapter.ViewHolder>() {
        class ViewHolder(val b: ItemPendingApprovalBinding) : RecyclerView.ViewHolder(b.root)
        override fun onCreateViewHolder(p: ViewGroup, t: Int) = ViewHolder(ItemPendingApprovalBinding.inflate(LayoutInflater.from(p.context), p, false))
        override fun getItemCount() = items.size
        override fun onBindViewHolder(holder: ViewHolder, pos: Int) {
            val item = items[pos]
            holder.b.adminHomeName.text = item.name
            holder.b.adminGroupName.text = item.group
            holder.b.adminLocation.text = item.location
            holder.b.adminDateText.text = "Submitted: ${item.submissionDate}"
            holder.b.adminTypeText.text = item.careType
        }
    }
}