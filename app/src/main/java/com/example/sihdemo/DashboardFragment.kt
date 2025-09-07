package com.example.sihdemo


import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.cardview.widget.CardView

class DashboardFragment : Fragment() {

    private lateinit var rvRecentAssessments: RecyclerView
    private lateinit var cardStartAssessment: CardView
    private lateinit var cardViewResults: CardView
    private lateinit var cardFindCoaches: CardView

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_dashboard, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        initViews(view)
        setupRecyclerView()
        setupClickListeners()
    }

    private fun initViews(view: View) {
        rvRecentAssessments = view.findViewById(R.id.rv_recent_assessments)
        cardStartAssessment = view.findViewById(R.id.card_start_assessment)
        cardViewResults = view.findViewById(R.id.card_view_results)
        cardFindCoaches = view.findViewById(R.id.card_find_coaches)
    }

    private fun setupRecyclerView() {
        rvRecentAssessments.layoutManager = LinearLayoutManager(context)

        // Dummy data for recent assessments
        val recentAssessments = listOf(
            RecentAssessment("100m Sprint", "Yesterday", "Completed", "85%"),
            RecentAssessment("Push-ups", "2 days ago", "Completed", "92%"),
            RecentAssessment("Sit-ups", "3 days ago", "Completed", "78%")
        )

        rvRecentAssessments.adapter = RecentAssessmentsAdapter(recentAssessments)
    }

    private fun setupClickListeners() {
        cardStartAssessment.setOnClickListener {
            Toast.makeText(context, "Opening Assessment Module...", Toast.LENGTH_SHORT).show()
            // Navigate to assessments fragment
            parentFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, AssessmentsFragment())
                .addToBackStack(null)
                .commit()
        }

        cardViewResults.setOnClickListener {
            Toast.makeText(context, "Opening Results Dashboard...", Toast.LENGTH_SHORT).show()
        }

        cardFindCoaches.setOnClickListener {
            Toast.makeText(context, "Finding Coaches Near You...", Toast.LENGTH_SHORT).show()
            // Navigate to coaches fragment
            parentFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, CoachesFragment())
                .addToBackStack(null)
                .commit()
        }
    }
}

// Data class for recent assessments
data class RecentAssessment(
    val testName: String,
    val date: String,
    val status: String,
    val accuracy: String
)
