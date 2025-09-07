package com.example.sihdemo

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.animation.AnimationUtils
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class SplashActivity : AppCompatActivity() {

    private lateinit var logoTextView: TextView
    private lateinit var titleTextView: TextView
    private lateinit var subtitleTextView: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setTheme(R.style.Theme_SIHdemo_Splash)
        setContentView(R.layout.activity_splash)

        initViews()
        startAnimations()
        navigateToMainActivity()
    }

    private fun initViews() {
        logoTextView = findViewById(R.id.tv_splash_logo)
        titleTextView = findViewById(R.id.tv_splash_title)
        subtitleTextView = findViewById(R.id.tv_splash_subtitle)
    }

    private fun startAnimations() {
        // Logo animation
        val logoAnimation = AnimationUtils.loadAnimation(this, R.anim.splash_logo_animation)
        logoTextView.startAnimation(logoAnimation)

        // Title animation with delay
        Handler(Looper.getMainLooper()).postDelayed({
            val titleAnimation = AnimationUtils.loadAnimation(this, R.anim.splash_title_animation)
            titleTextView.startAnimation(titleAnimation)
            titleTextView.alpha = 1f
        }, 800)

        // Subtitle animation with delay
        Handler(Looper.getMainLooper()).postDelayed({
            val subtitleAnimation = AnimationUtils.loadAnimation(this, R.anim.splash_subtitle_animation)
            subtitleTextView.startAnimation(subtitleAnimation)
            subtitleTextView.alpha = 1f
        }, 1200)
    }

    private fun navigateToMainActivity() {
        Handler(Looper.getMainLooper()).postDelayed({
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            overridePendingTransition(R.anim.fade_in, R.anim.fade_out)
            finish()
        }, 3000)
    }
}
