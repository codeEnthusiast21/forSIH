package com.example.sihdemo

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.button.MaterialButton

class FitnessTestsAdapter(
    private val tests: List<FitnessTest>,
    private val onTestClick: (FitnessTest) -> Unit
) : RecyclerView.Adapter<FitnessTestsAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val testIcon: TextView = view.findViewById(R.id.tv_test_icon)
        val testName: TextView = view.findViewById(R.id.tv_test_name)
        val testDescription: TextView = view.findViewById(R.id.tv_test_description)
        val testDifficulty: TextView = view.findViewById(R.id.tv_test_difficulty)
        val startButton: MaterialButton = view.findViewById(R.id.btn_start_test)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_fitness_test, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val test = tests[position]
        holder.testIcon.text = test.icon
        holder.testName.text = test.name
        holder.testDescription.text = test.description
        holder.testDifficulty.text = test.difficulty

        holder.startButton.setOnClickListener {
            onTestClick(test)
        }
    }

    override fun getItemCount() = tests.size
}
