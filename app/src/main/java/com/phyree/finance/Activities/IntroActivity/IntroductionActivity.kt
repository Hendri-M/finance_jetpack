package com.phyree.finance.Activities.IntroActivity

import android.content.Intent
import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.phyree.finance.Activities.IntroActivity.screens.IntroScreen
import com.phyree.finance.Activities.DashboardActivity.MainActivity

class IntroductionActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            IntroScreen (onStartClick = {
                startActivity(Intent(this, MainActivity::class.java))
            })
        }
    }
}