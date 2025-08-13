package com.phyree.finance.Activities.DashboardActivity

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.phyree.finance.Activities.DashboardActivity.screens.MainScreen
import com.phyree.finance.Activities.ReportActivity.ReportActivity
import com.phyree.finance.ViewModel.MainViewModel
import com.phyree.finance.ui.theme.FinanceTheme

class MainActivity : ComponentActivity() {
    private val mainView : MainViewModel by viewModels()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MainScreen(expenses = mainView.loadData(), onCardClick = {
                startActivity(Intent(this, ReportActivity::class.java))
            })
        }
    }
}