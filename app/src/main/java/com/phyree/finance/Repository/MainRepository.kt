package com.phyree.finance.Repository

import com.phyree.finance.Domain.BudgetDomain
import com.phyree.finance.Domain.ExpenseDomain

class MainRepository {
    val items = mutableListOf(
        ExpenseDomain("Restaurant", 500.23, "resturant", "18 June 2025 19:45"),
        ExpenseDomain("McDonald", 569.0, "mcdonald", "20 June 2025 08:00"),
        ExpenseDomain("Cinema", 250.0, "cinema", "22 June 2025 20:23"),
        ExpenseDomain("Restaurant", 344.6, "resturant", "23 June 2025 12:54")
    )

    val budget = mutableListOf(
        BudgetDomain("Food", 5000.0, 50.0),
        BudgetDomain("Transport", 3000.0, 30.0),
        BudgetDomain("Entertainment", 2000.0, 20.0),
        BudgetDomain("Other", 1000.0, 10.0),
    )
}