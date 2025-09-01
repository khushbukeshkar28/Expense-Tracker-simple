package com.example.expensetrackerapp.roomdatabase

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query


@Dao
interface ExpenseDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertExpense(expense: Expense)

    @Delete
    suspend fun deleteExpense(expense: Expense)

    @Query("SELECT * FROM expense_table ORDER BY date DESC")
    fun getAllExpenses(): LiveData<List<Expense>>

    @Query("SELECT SUM(amount) FROM expense_table")
    fun getTotalBalance(): LiveData<Double>

    @Query("SELECT IFNULL(SUM(amount), 0) FROM expense_table WHERE type = 'income'")
    fun getTotalIncome(): LiveData<Double>

    @Query("SELECT IFNULL(SUM(amount), 0) FROM expense_table WHERE type = 'expense'")
    fun getTotalExpense(): LiveData<Double>


}