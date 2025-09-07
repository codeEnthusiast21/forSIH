package com.example.sihdemo


import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class AssessmentsFragment : Fragment() {

    private lateinit var rvFitnessTests: RecyclerView

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_assessments, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        initViews(view)
        setupRecyclerView()
    }

    private fun initViews(view: View) {
        rvFitnessTests = view.findViewById(R.id.rv_fitness_tests)
    }

    private fun setupRecyclerView() {
        rvFitnessTests.layoutManager = LinearLayoutManager(context)

        // Dummy data for fitness tests
        val fitnessTests = listOf(
            FitnessTest("🏃", "100m Sprint", "Sprint 100 meters as fast as you can", "High", "speed"),
            FitnessTest("💪", "Push-ups", "Do as many push-ups as you can in 60 seconds", "Medium", "strength"),
            FitnessTest("🤸", "Sit-ups", "Complete maximum sit-ups in 60 seconds", "Medium", "core"),
            FitnessTest("🏃‍♂️", "1500m Run", "Complete 1500m run for endurance test", "High", "endurance"),
            FitnessTest("🤾", "Vertical Jump", "Jump as high as you can from standing position", "Low", "power"),
            FitnessTest("🏋️", "Plank Hold", "Hold plank position for maximum time", "Low", "core"),
            FitnessTest("🎯", "Balance Test", "Stand on one foot for maximum time", "Low", "balance"),
            FitnessTest("⚡", "Agility Ladder", "Complete agility ladder drill as fast as possible", "Medium", "agility")
        )

        rvFitnessTests.adapter = FitnessTestsAdapter(fitnessTests) { test ->
            // Handle test selection
            startFitnessTest(test)
        }
    }

    private fun startFitnessTest(test: FitnessTest) {
        // This would normally start the video recording activity
        android.widget.Toast.makeText(
            context,
            "Starting ${test.name} assessment with AI monitoring...",
            android.widget.Toast.LENGTH_LONG
        ).show()
    }
}

// Data class for fitness tests
data class FitnessTest(
    val icon: String,
    val name: String,
    val description: String,
    val difficulty: String,
    val category: String
)
