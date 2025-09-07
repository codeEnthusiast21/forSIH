package com.example.sihdemo

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.button.MaterialButton

class AssessmentCampsAdapter(
    private val camps: List<AssessmentCamp>,
    private val onRegisterClick: (AssessmentCamp) -> Unit
) : RecyclerView.Adapter<AssessmentCampsAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val campName: TextView = view.findViewById(R.id.tv_camp_name)
        val campLocation: TextView = view.findViewById(R.id.tv_camp_location)
        val campDate: TextView = view.findViewById(R.id.tv_camp_date)
        val campDescription: TextView = view.findViewById(R.id.tv_camp_description)
        val campStatus: TextView = view.findViewById(R.id.tv_camp_status)
        val registerButton: MaterialButton = view.findViewById(R.id.btn_register_camp)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_assessment_camp, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val camp = camps[position]
        holder.campName.text = camp.name
        holder.campLocation.text = camp.location
        holder.campDate.text = camp.date
        holder.campDescription.text = camp.description
        holder.campStatus.text = camp.status

        holder.registerButton.setOnClickListener {
            onRegisterClick(camp)
        }

        // Disable registration if camp is closed
        if (camp.status == "Registration Closed") {
            holder.registerButton.isEnabled = false
            holder.registerButton.text = "Closed"
        }
    }

    override fun getItemCount() = camps.size
}
