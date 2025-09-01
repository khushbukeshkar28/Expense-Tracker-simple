package com.example.expensetrackerapp.viewmodel

import ExpenseRepository
import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope

import com.example.expensetrackerapp.roomdatabase.Expense
import com.example.expensetrackerapp.roomdatabase.ExpenseDatabase
import kotlinx.coroutines.launch

class ExpenseViewModel(application: Application) : AndroidViewModel(application) {

    private  val repo : ExpenseRepository

    val allExpense: LiveData<List<Expense>>
    val totalBalance: LiveData<Double>
    val totalExpense : LiveData<Double>
    val totalIncome : LiveData<Double>

    init {
        val dao = ExpenseDatabase.getDatabase(application).expenseDao()
        repo = ExpenseRepository(dao)
        allExpense = repo.allExpenses
        totalBalance = repo.totalBalance
       totalExpense = repo.totalExpense
       totalIncome = repo.totalIncome
    }

    fun insert(expense: Expense) = viewModelScope.launch {
        repo.insert(expense)
    }

    fun delete(expense: Expense) = viewModelScope.launch {
        repo.delete(expense)
    }
}