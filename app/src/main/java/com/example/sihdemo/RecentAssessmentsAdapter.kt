package com.example.sihdemo

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class RecentAssessmentsAdapter(
    private val assessments: List<RecentAssessment>
) : RecyclerView.Adapter<RecentAssessmentsAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val testName: TextView = view.findViewById(R.id.tv_test_name)
        val date: TextView = view.findViewById(R.id.tv_date)
        val status: TextView = view.findViewById(R.id.tv_status)
        val accuracy: TextView = view.findViewById(R.id.tv_accuracy)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_recent_assessment, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val assessment = assessments[position]
        holder.testName.text = assessment.testName
        holder.date.text = assessment.date
        holder.status.text = assessment.status
        holder.accuracy.text = assessment.accuracy
    }

    override fun getItemCount() = assessments.size
}
