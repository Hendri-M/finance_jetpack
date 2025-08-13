package com.phyree.finance.Activities.ReportActivity.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.constraintlayout.compose.ConstraintLayout
import com.phyree.finance.Activities.DashboardActivity.components.BottomNavBar
import com.phyree.finance.Activities.ReportActivity.components.BudgetItem
import com.phyree.finance.Activities.ReportActivity.components.CenterStatsCard
import com.phyree.finance.Activities.ReportActivity.components.GradientHeader
import com.phyree.finance.Activities.ReportActivity.components.SummaryColumns
import com.phyree.finance.Domain.BudgetDomain
import com.phyree.finance.R

@Composable
fun ReportScreen(
    budgets: List<BudgetDomain>,
    onBack: () -> Unit
) {
    ConstraintLayout(modifier = Modifier.fillMaxSize()) {
        val (scrollRef, bottomBarRef) = createRefs()

        ReportContent(
            budgets = budgets,
            onBack = onBack,
            modifier = Modifier.constrainAs(scrollRef) {
                top.linkTo(parent.top)
                start.linkTo(parent.start)
                end.linkTo(parent.end)
                bottom.linkTo(bottomBarRef.top)
            },
        )

        BottomNavBar(
            modifier = Modifier
                .height(80.dp)
                .constrainAs(bottomBarRef) {
                    start.linkTo(parent.start)
                    bottom.linkTo(parent.bottom)
                    end.linkTo(parent.end)
                },
            onMenuSelected = { itemId ->
                if(itemId == R.id.wallet) {

                }
            }

        )
    }
}

@Composable
fun ReportContent(
    budgets: List<BudgetDomain>,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier.background(Color.White),
    ) {
        item {
            ConstraintLayout(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(420.dp)
            ) {
                val (header, card) = createRefs()

                GradientHeader(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(250.dp)
                        .constrainAs(header) {
                            top.linkTo(parent.top)
                            start.linkTo(parent.start)
                            end.linkTo(parent.end)
                        },

                    onBack = onBack,
                )

                CenterStatsCard(
                    modifier = Modifier
                        .fillMaxWidth()
                        .wrapContentHeight()
                        .padding(horizontal = 24.dp)
                        .constrainAs(card) {
                            top.linkTo(header.bottom)
                            bottom.linkTo(header.bottom)
                            start.linkTo(parent.start)
                            end.linkTo(parent.end)
                        }
                )
            }
        }

        item {
            SummaryColumns(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp)
                    .background(
                        color = colorResource(R.color.light_blue),
                        shape = RoundedCornerShape(12.dp)
                    )
                    .padding(8.dp)
            )
        }

        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 16.dp)
                    .padding(horizontal = 24.dp),
                horizontalArrangement = Arrangement.SpaceBetween,

            ) {
                Text(
                    text = "My Budget", fontSize = 19.sp, fontWeight = FontWeight.Bold,
                    color = colorResource(R.color.dark_blue)
                )
                Text(text = "Edit", color = colorResource(R.color.dark_blue))
            }
        }

        itemsIndexed(budgets) {idx, item ->
            BudgetItem(item, idx)
        }
    }
}

@Composable
@Preview
fun ReportScreenPreview() {
    ReportScreen(
        budgets = listOf(
            BudgetDomain("Food", 5000.0, 50.0),
            BudgetDomain("Transport", 3000.0, 30.0),
            BudgetDomain("Entertainment", 2000.0, 20.0),
            BudgetDomain("Other", 1000.0, 10.0),
        ),
        onBack = {}
    )
}