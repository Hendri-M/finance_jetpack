package com.phyree.finance.Activities.DashboardActivity.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.phyree.finance.R

@Composable
@Preview
fun CardSection(
    onClick: () -> Unit = {}
) {
    Box(modifier = Modifier
        .padding(horizontal = 16.dp)
        .height(230.dp)
        .fillMaxWidth()
        .clip(RoundedCornerShape(16.dp))
        .clickable{onClick()}
        ) {
        Image(painter = painterResource(R.drawable.card),
            contentDescription = null,
            modifier = Modifier.matchParentSize(),
            contentScale = ContentScale.Crop
        )
        Image(painter = painterResource(R.drawable.sim),
            contentDescription = null,
            modifier = Modifier.align(Alignment.TopEnd)
                .padding(18.dp),
            contentScale = ContentScale.Crop
        )
        Image(painter = painterResource(R.drawable.visa),
            contentDescription = null,
            modifier = Modifier.align(Alignment.TopStart)
                .padding(18.dp),
            contentScale = ContentScale.Crop
        )
        Text(text = "1234 5678 9101", color = Color.White,
            modifier = Modifier.align(Alignment.CenterStart)
                .padding(start = 16.dp, bottom = 16.dp)
        )
        Text(text = "03/30", color = Color.White,
            modifier = Modifier.align(Alignment.CenterEnd)
                .padding(end = 16.dp, bottom = 16.dp)
        )
        Box(modifier = Modifier
            .fillMaxWidth()
            .height(90.dp)
            .align(Alignment.BottomCenter)
            .clip(RoundedCornerShape(bottomStart = 12.dp, bottomEnd = 12.dp))
            .background(Color.White.copy(0.25f))
            .padding(16.dp)
        ) {
            Column {
                Text(text = "Your Balance",
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp)
                Text(text = "Rp 15.000.000,00",
                    color = Color.White,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 24.sp)
            }
        }

    }
}