package com.phyree.finance.Domain

import java.io.Serializable


data class ExpenseDomain(
    val title: String = "",
    val amount: Double = 0.0,
    val pic: String = "",
    val time: String = ""
) : Serializable {

}
