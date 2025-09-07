package com.example.sihdemo


import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.button.MaterialButton

class CoachesAdapter(
    private val coaches: List<Coach>,
    private val onContactClick: (Coach) -> Unit
) : RecyclerView.Adapter<CoachesAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val coachAvatar: TextView = view.findViewById(R.id.tv_coach_avatar)
        val coachName: TextView = view.findViewById(R.id.tv_coach_name)
        val coachSpecialization: TextView = view.findViewById(R.id.tv_coach_specialization)
        val coachExperience: TextView = view.findViewById(R.id.tv_coach_experience)
        val coachContact: TextView = view.findViewById(R.id.tv_coach_contact)
        val contactButton: MaterialButton = view.findViewById(R.id.btn_contact_coach)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_coach, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val coach = coaches[position]
        holder.coachAvatar.text = coach.avatar
        holder.coachName.text = coach.name
        holder.coachSpecialization.text = coach.specialization
        holder.coachExperience.text = coach.experience
        holder.coachContact.text = coach.contact

        holder.contactButton.setOnClickListener {
            onContactClick(coach)
        }
    }

    override fun getItemCount() = coaches.size
}
