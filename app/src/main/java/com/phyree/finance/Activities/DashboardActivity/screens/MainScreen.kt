package com.phyree.finance.Activities.DashboardActivity.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.phyree.finance.Activities.DashboardActivity.components.ActionButtonRow
import com.phyree.finance.Activities.DashboardActivity.components.BottomNavBar
import com.phyree.finance.Activities.DashboardActivity.components.CardSection
import com.phyree.finance.Activities.DashboardActivity.components.ExpenseItem
import com.phyree.finance.Activities.DashboardActivity.components.HeaderSection
import com.phyree.finance.Domain.ExpenseDomain
import com.phyree.finance.R

@Composable
@Preview(showBackground = true)
fun MainScreenView() {
    val expenses = listOf(
        ExpenseDomain("Restaurant", 500.23, "restaurant", "18 June 2025 19:45"),
        ExpenseDomain("McDonald", 569.0, "mcdonald", "20 June 2025 08:00"),
        ExpenseDomain("Cinema", 250.0, "cinema", "22 June 2025 20:23"),
        ExpenseDomain("Restaurant", 344.6, "resturant", "23 June 2025 12:54")
    )

    MainScreen(expenses = expenses)
}

@Composable
fun MainScreen(
    onCardClick: () -> Unit = {},
    expenses: List<ExpenseDomain>,
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(color = Color.White)
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(bottom = 100.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item { HeaderSection() }
            item { CardSection(onClick = onCardClick) }
            item { ActionButtonRow() }
            items(expenses) { item -> ExpenseItem(item) }
        }

        BottomNavBar(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .height(100.dp),
            onMenuSelected = { selected ->
                if (selected == R.id.wallet) {
                }
            })
    }
}