package com.example.expensetrackerapp.roomdatabase

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "expense_table")
data class Expense(
//    @PrimaryKey (autoGenerate = true)
//    val id: Int = 0,
//    val type: String, // e.g Salary, food
//    val amount: Double, // positive for income, negative
//    val category: String, // e.g Income, food, travel
//    val date: Long = System.currentTimeMillis()
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val amount: Double,
    val category: String,
    val date: Long = System.currentTimeMillis(),
    val type: String
)
