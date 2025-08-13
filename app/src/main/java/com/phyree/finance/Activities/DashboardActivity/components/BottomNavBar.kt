package com.phyree.finance.Activities.DashboardActivity.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.phyree.finance.R

@Composable
fun BottomNavBar(onMenuSelected: (Int) -> Unit, modifier: Modifier) {
    NavigationBar(
        containerColor = colorResource(R.color.light_grey),
        modifier = modifier
            .fillMaxWidth()
            .height(50.dp)
    ) {
        NavigationBarItem(
            selected = true,
            onClick = { onMenuSelected(R.id.wallet) },
            icon = {
                Image(
                    painter = painterResource(R.drawable.wallet),
                    contentDescription = null
                )
            },
            label = { Text(text = "Home") }
        )
        NavigationBarItem(
            selected = false,
            onClick = { onMenuSelected(R.id.market) },
            icon = {
                Image(
                    painter = painterResource(R.drawable.market),
                    contentDescription = null
                )
            },
            label = { Text(text = "Market") }
        )
        NavigationBarItem(
            selected = false,
            onClick = { onMenuSelected(R.id.trade) },
            icon = {
                Image(
                    painter = painterResource(R.drawable.trade),
                    contentDescription = null
                )
            },
            label = { Text(text = "Trade") }
        )
        NavigationBarItem(
            selected = false,
            onClick = { onMenuSelected(R.id.futures) },
            icon = {
                Image(
                    painter = painterResource(R.drawable.futures),
                    contentDescription = null
                )
            },
            label = { Text(text = "Futures") }
        )
        NavigationBarItem(
            selected = false,
            onClick = { onMenuSelected(R.id.profile) },
            icon = {
                Image(
                    painter = painterResource(R.drawable.profile),
                    contentDescription = null
                )
            },
            label = { Text(text = "Profile") }
        )

    }
}