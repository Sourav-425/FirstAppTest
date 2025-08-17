package com.example.myapplication





import android.animation.ObjectAnimator
import android.graphics.Color
import android.os.Bundle
import android.view.animation.DecelerateInterpolator
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    private var score = 0

    private lateinit var scoreTextView: TextView
    private lateinit var tapButton: Button
    private lateinit var resetButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        scoreTextView = findViewById(R.id.scoreTextView)
        tapButton = findViewById(R.id.tapButton)
        resetButton = findViewById(R.id.resetButton)

        tapButton.setOnClickListener {
            score++
            updateScore()
            animateScore()
        }

        resetButton.setOnClickListener {
            score = 0
            updateScore()
        }
    }

    private fun updateScore() {
        scoreTextView.text = "Score: $score"
    }

    private fun animateScore() {
        val scaleUp = ObjectAnimator.ofFloat(scoreTextView, "scaleX", 1f, 1.5f)
        val scaleDown = ObjectAnimator.ofFloat(scoreTextView, "scaleX", 1.5f, 1f)

        scaleUp.duration = 150
        scaleDown.duration = 150

        scaleUp.interpolator = DecelerateInterpolator()
        scaleDown.interpolator = DecelerateInterpolator()

        scaleUp.start()
        scaleUp.addListener(object : android.animation.Animator.AnimatorListener {
            override fun onAnimationStart(animation: android.animation.Animator) {}
            override fun onAnimationEnd(animation: android.animation.Animator) {
                scaleDown.start()
            }
            override fun onAnimationCancel(animation: android.animation.Animator) {}
            override fun onAnimationRepeat(animation: android.animation.Animator) {}
        })
    }
}
