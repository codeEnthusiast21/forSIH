package com.example.sihdemo

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView

class ProfileFragment : Fragment() {

    private lateinit var rvAchievements: RecyclerView

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_profile, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        initViews(view)
        setupRecyclerView()
    }

    private fun initViews(view: View) {
        rvAchievements = view.findViewById(R.id.rv_achievements)
    }

    private fun setupRecyclerView() {
        rvAchievements.layoutManager = GridLayoutManager(context, 2)

        // Dummy achievements data
        val achievements = listOf(
            Achievement("🏃", "Speed Demon", "Complete 100m in under 12 seconds"),
            Achievement("💪", "Iron Will", "Complete 50+ push-ups"),
            Achievement("🎯", "Consistent", "Complete 10 assessments"),
            Achievement("🏆", "Top 50", "Reach top 50 in leaderboard"),
            Achievement("⚡", "Lightning", "Complete 5 tests in one day"),
            Achievement("🔥", "Streak Master", "7-day assessment streak"),
            Achievement("👑", "Elite", "Score 90%+ accuracy"),
            Achievement("🎖️", "Champion", "Win monthly challenge")
        )

        rvAchievements.adapter = AchievementsAdapter(achievements)
    }
}

// Data class for achievements
data class Achievement(
    val icon: String,
    val title: String,
    val description: String
)
