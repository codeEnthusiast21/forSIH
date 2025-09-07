package com.example.sihdemo


import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class CertifiedCoachesTabFragment : Fragment() {

    private lateinit var rvCertifiedCoaches: RecyclerView

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.tab_certified_coaches, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        initViews(view)
        setupRecyclerView()
    }

    private fun initViews(view: View) {
        rvCertifiedCoaches = view.findViewById(R.id.rv_certified_coaches)
    }

    private fun setupRecyclerView() {
        rvCertifiedCoaches.layoutManager = LinearLayoutManager(context)

        // Dummy certified coaches data
        val certifiedCoaches = listOf(
            Coach("👨‍🏫", "Rahul Dravid", "Cricket Specialist", "⭐ 15 years experience", "📞 +91-9876543210"),
            Coach("👩‍🏫", "Mary Kom", "Boxing Coach", "⭐ 12 years experience", "📞 +91-9876543211"),
            Coach("👨‍🏫", "Pullela Gopichand", "Badminton Coach", "⭐ 18 years experience", "📞 +91-9876543212"),
            Coach("👩‍🏫", "Anju Bobby George", "Athletics Coach", "⭐ 10 years experience", "📞 +91-9876543213"),
            Coach("👨‍🏫", "Mahesh Bhupathi", "Tennis Coach", "⭐ 14 years experience", "📞 +91-9876543214"),
            Coach("👩‍🏫", "Saina Nehwal", "Badminton Specialist", "⭐ 8 years experience", "📞 +91-9876543215"),
            Coach("👨‍🏫", "Vishwanathan Anand", "Chess Strategy", "⭐ 20 years experience", "📞 +91-9876543216"),
            Coach("👩‍🏫", "Karnam Malleswari", "Weightlifting Coach", "⭐ 16 years experience", "📞 +91-9876543217"),
            Coach("👨‍🏫", "Bhaichung Bhutia", "Football Coach", "⭐ 11 years experience", "📞 +91-9876543218"),
            Coach("👩‍🏫", "Geeta Phogat", "Wrestling Coach", "⭐ 9 years experience", "📞 +91-9876543219")
        )

        rvCertifiedCoaches.adapter = CoachesAdapter(certifiedCoaches) { coach ->
            android.widget.Toast.makeText(
                context,
                "Contacting ${coach.name}...",
                android.widget.Toast.LENGTH_SHORT
            ).show()
        }
    }
}

// Data class for coaches
data class Coach(
    val avatar: String,
    val name: String,
    val specialization: String,
    val experience: String,
    val contact: String
)
