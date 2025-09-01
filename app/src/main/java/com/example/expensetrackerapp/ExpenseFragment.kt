package com.example.expensetrackerapp

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.expensetrackerapp.adapter.ExpenseAdapter
import com.example.expensetrackerapp.databinding.FragmentExpenseBinding
import com.example.expensetrackerapp.roomdatabase.Expense
import com.example.expensetrackerapp.viewmodel.ExpenseViewModel


class ExpenseFragment : Fragment() {
private var _binding: FragmentExpenseBinding? = null
    private val binding get() = _binding!!
private val viewModel: ExpenseViewModel by viewModels()


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentExpenseBinding.inflate(inflater, container, false)

//        val adapter = ExpenseAdapter()
        val adapter = ExpenseAdapter { expense ->
            viewModel.delete(expense)
        }
        binding.recyclerView.adapter = adapter
        binding.recyclerView.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerView.adapter = adapter

        //observe data
        viewModel.allExpense.observe(viewLifecycleOwner) { expenses ->
            adapter.submitList(expenses)
        }
        viewModel.totalBalance.observe(viewLifecycleOwner) {
            binding.tvbalance.text = "Balance: ₹${it ?: 0.0}"
        }
        viewModel.totalIncome.observe(viewLifecycleOwner) {
            binding.tvincome.text = "Income: ₹${it ?: 0.0}"
        }

        viewModel.totalExpense.observe(viewLifecycleOwner) {
            binding.tvExpense.text = "Expense: ₹${it ?: 0.0}"
        }



        //add button click

        binding.btnAdd.setOnClickListener{
            val amount = binding.etAmount.text.toString().toDoubleOrNull()
            val category = binding .etCategory.text.toString()
            val  type = if (binding.radioIncome.isChecked) "income" else "expense"

            if (amount != null && category.isNotEmpty()){
                val expense = Expense(type = type, amount = amount, category = category)
                viewModel.insert(expense)
                binding.etAmount.text.clear()
                binding.etCategory.text.clear()
            }else{
                Toast.makeText(requireContext(),"Enter valid data", Toast.LENGTH_SHORT).show()
            }
        }
        return binding.root

    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

}