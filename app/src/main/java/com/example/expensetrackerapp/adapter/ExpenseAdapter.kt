package com.example.expensetrackerapp.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil

import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import androidx.room.Delete
import com.example.expensetrackerapp.databinding.ItemExpenseBinding
import com.example.expensetrackerapp.roomdatabase.Expense

class ExpenseAdapter (private val onDeleteClick: (Expense) -> Unit):
    ListAdapter<Expense,ExpenseAdapter.ExpenseViewHolder> (DiffCallback()){

    class ExpenseViewHolder (private val binding: ItemExpenseBinding):
        RecyclerView.ViewHolder(binding.root) {
        fun bind(expense: Expense, onDeleteClick: (Expense) -> Unit) {
            binding.tvCategory.text = expense.category
            binding.tvAmount.text = "₹${expense.amount}"
            binding.tvType.text = expense.type
            binding.btnDelete.setOnClickListener{
                onDeleteClick(expense)
            }
        }


    }
   class DiffCallback :DiffUtil.ItemCallback<Expense>(){
       override fun areItemsTheSame(oldItem: Expense, newItem: Expense) = oldItem.id == newItem.id

       override fun areContentsTheSame(oldItem: Expense, newItem: Expense) = oldItem ==newItem
   }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ExpenseViewHolder {
        val binding = ItemExpenseBinding.inflate(LayoutInflater.from(parent.context),parent,false)
        return ExpenseViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ExpenseViewHolder, position: Int) {
        val expense = getItem(position)
        holder.bind(expense, onDeleteClick)
    }
}