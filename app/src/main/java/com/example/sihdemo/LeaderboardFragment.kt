package com.example.sihdemo


import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class LeaderboardFragment : Fragment() {

    private lateinit var rvLeaderboard: RecyclerView

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_leaderboard, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        initViews(view)
        setupRecyclerView()
    }

    private fun initViews(view: View) {
        rvLeaderboard = view.findViewById(R.id.rv_leaderboard)
    }

    private fun setupRecyclerView() {
        rvLeaderboard.layoutManager = LinearLayoutManager(context)

        // Dummy leaderboard data (starting from rank 4 since top 3 are shown separately)
        val leaderboardData = listOf(
            LeaderboardEntry(4, "Virat Kohli", "Cricket", 2450),
            LeaderboardEntry(5, "Saina Nehwal", "Badminton", 2380),
            LeaderboardEntry(6, "Mary Kom", "Boxing", 2320),
            LeaderboardEntry(7, "Sunil Chhetri", "Football", 2280),
            LeaderboardEntry(8, "Hima Das", "Athletics", 2250),
            LeaderboardEntry(9, "Bajrang Punia", "Wrestling", 2220),
            LeaderboardEntry(10, "Mirabai Chanu", "Weightlifting", 2180),
            LeaderboardEntry(11, "Kidambi Srikanth", "Badminton", 2150),
            LeaderboardEntry(12, "Vinesh Phogat", "Wrestling", 2120),
            LeaderboardEntry(13, "Neeraj Chopra", "Athletics", 2090)
        )

        rvLeaderboard.adapter = LeaderboardAdapter(leaderboardData)
    }
}

// Data class for leaderboard entries
data class LeaderboardEntry(
    val rank: Int,
    val name: String,
    val sport: String,
    val points: Int
)
