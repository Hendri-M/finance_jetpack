package com.phyree.finance.Activities.ReportActivity.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.phyree.finance.R

@Composable
fun SummaryColumns(modifier: Modifier = Modifier) {
    Row(
        modifier = modifier.height(IntrinsicSize.Min),
        verticalAlignment = Alignment.CenterVertically
    ) {
        SummaryColumn(
            title = "Total Balance",
            value = "Rp.9.874.650",
            percent = "+12%",
            percentColor = Color(0xFF2D9378),
            modifier = Modifier.weight(1f)
        )
        VerticalDivider()
        SummaryColumn(
            title = "Outcome",
            value = "Rp.5.500.000",
            percent = "-5%",
            percentColor = Color(0xFFEF2642),
            modifier = Modifier.weight(1f)
        )
        VerticalDivider()
        SummaryColumn(
            title = "Saving",
            value = "Rp.3.267.000",
            percent = "+20%",
            percentColor = Color(0xFF2D9378),
            modifier = Modifier.weight(1f)
        )
    }
}

@Composable
@Preview
fun SummaryColumnsPreview() {
    SummaryColumns()
}

@Composable
fun SummaryColumn(
    title: String,
    value: String,
    percent: String,
    percentColor: Color,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.padding(vertical = 4.dp, horizontal = 8.dp)) {
        Text(text = title, color = colorResource(R.color.dark_blue))
        Text(
            text = value,
            color = Color.Black,
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(vertical = 4.dp),
        )
        Text(text = percent, color = percentColor)
    }
}