package com.example.sihdemo

import android.os.Bundle
import android.view.animation.AnimationUtils
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.android.material.appbar.MaterialToolbar

class MainActivity : AppCompatActivity() {

    private lateinit var bottomNavigation: BottomNavigationView
    private lateinit var toolbar: MaterialToolbar

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        initViews()
        setupNavigation()
        animateToolbar()

        // Set default fragment
        if (savedInstanceState == null) {
            replaceFragment(DashboardFragment())
        }
    }

    private fun initViews() {
        bottomNavigation = findViewById(R.id.bottom_navigation)
        toolbar = findViewById(R.id.toolbar)

        // Setup toolbar
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayShowTitleEnabled(true)
    }

    private fun animateToolbar() {
        val slideDown = AnimationUtils.loadAnimation(this, R.anim.slide_down)
        toolbar.startAnimation(slideDown)
    }

    private fun setupNavigation() {
        bottomNavigation.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_dashboard -> {
                    replaceFragment(DashboardFragment())
                    updateToolbarTitle("🏆 SIH FITNESS ASSESSMENT")
                    true
                }
                R.id.nav_assessments -> {
                    replaceFragment(AssessmentsFragment())
                    updateToolbarTitle("📊 FITNESS ASSESSMENTS")
                    true
                }
                R.id.nav_leaderboard -> {
                    replaceFragment(LeaderboardFragment())
                    updateToolbarTitle("🏅 LEADERBOARD")
                    true
                }
                R.id.nav_coaches -> {
                    replaceFragment(CoachesFragment())
                    updateToolbarTitle("🏃 COACHES & CAMPS")
                    true
                }
                R.id.nav_profile -> {
                    replaceFragment(ProfileFragment())
                    updateToolbarTitle("👤 MY PROFILE")
                    true
                }
                else -> false
            }
        }
    }

    private fun replaceFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .setCustomAnimations(
                R.anim.slide_in_right,
                R.anim.slide_out_left,
                R.anim.slide_in_right,
                R.anim.slide_out_left
            )
            .replace(R.id.fragment_container, fragment)
            .commit()
    }

    private fun updateToolbarTitle(title: String) {
        toolbar.title = title
        // Animate title change
        val fadeIn = AnimationUtils.loadAnimation(this, R.anim.fade_in)
        toolbar.startAnimation(fadeIn)
    }
}
