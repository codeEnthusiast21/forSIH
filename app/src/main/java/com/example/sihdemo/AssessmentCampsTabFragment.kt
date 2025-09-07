package com.example.sihdemo


import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class AssessmentCampsTabFragment : Fragment() {

    private lateinit var rvAssessmentCamps: RecyclerView

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.tab_assessment_camps, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        initViews(view)
        setupRecyclerView()
    }

    private fun initViews(view: View) {
        rvAssessmentCamps = view.findViewById(R.id.rv_assessment_camps)
    }

    private fun setupRecyclerView() {
        rvAssessmentCamps.layoutManager = LinearLayoutManager(context)

        // Dummy assessment camps data
        val assessmentCamps = listOf(
            AssessmentCamp(
                "Mumbai Cricket Assessment Camp",
                "📍 Wankhede Stadium, Mumbai",
                "📅 15-20 September 2025",
                "Comprehensive fitness assessment for cricket players including batting, bowling, and fielding tests.",
                "Open"
            ),
            AssessmentCamp(
                "Delhi Football Training Camp",
                "📍 JLN Stadium, New Delhi",
                "📅 22-28 September 2025",
                "Football-specific fitness tests including agility, speed, and endurance assessments.",
                "Open"
            ),
            AssessmentCamp(
                "Bangalore Badminton Camp",
                "📍 Kanteerava Stadium, Bangalore",
                "📅 1-5 October 2025",
                "Badminton fitness evaluation covering court movement, reaction time, and stamina.",
                "Registration Closed"
            ),
            AssessmentCamp(
                "Chennai Swimming Assessment",
                "📍 Dr. Raman Pool, Chennai",
                "📅 8-12 October 2025",
                "Swimming technique analysis and endurance testing for competitive swimmers.",
                "Open"
            ),
            AssessmentCamp(
                "Kolkata Athletics Meet",
                "📍 Salt Lake Stadium, Kolkata",
                "📅 15-20 October 2025",
                "Track and field events assessment including sprints, jumps, and throws.",
                "Open"
            ),
            AssessmentCamp(
                "Hyderabad Wrestling Camp",
                "📍 GMC Balayogi Stadium, Hyderabad",
                "📅 25-30 October 2025",
                "Wrestling-specific fitness tests focusing on strength, flexibility, and technique.",
                "Open"
            )
        )

        rvAssessmentCamps.adapter = AssessmentCampsAdapter(assessmentCamps) { camp ->
            android.widget.Toast.makeText(
                context,
                "Registering for ${camp.name}...",
                android.widget.Toast.LENGTH_SHORT
            ).show()
        }
    }
}

// Data class for assessment camps
data class AssessmentCamp(
    val name: String,
    val location: String,
    val date: String,
    val description: String,
    val status: String
)
