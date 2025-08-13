package com.phyree.finance.ViewModel

import androidx.lifecycle.ViewModel
import com.phyree.finance.Repository.MainRepository

class MainViewModel (val repository: MainRepository): ViewModel() {
    constructor(): this(MainRepository())

    fun loadData() = repository.items
    fun loadBudget() = repository.budget
}