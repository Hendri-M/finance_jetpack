package com.phyree.finance.Domain

import java.io.Serializable

data class BudgetDomain(
    val title: String = "",
    val amount: Double = 0.0,
    val percent: Double = 0.0,
) : Serializable
