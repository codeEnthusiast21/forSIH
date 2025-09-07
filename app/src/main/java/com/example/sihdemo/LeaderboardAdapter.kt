package com.example.sihdemo


import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class LeaderboardAdapter(
    private val entries: List<LeaderboardEntry>
) : RecyclerView.Adapter<LeaderboardAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val rank: TextView = view.findViewById(R.id.tv_rank)
        val athleteName: TextView = view.findViewById(R.id.tv_athlete_name)
        val athleteSport: TextView = view.findViewById(R.id.tv_athlete_sport)
        val points: TextView = view.findViewById(R.id.tv_points)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_leaderboard, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val entry = entries[position]
        holder.rank.text = entry.rank.toString()
        holder.athleteName.text = entry.name
        holder.athleteSport.text = entry.sport
        holder.points.text = entry.points.toString()
    }

    override fun getItemCount() = entries.size
}
