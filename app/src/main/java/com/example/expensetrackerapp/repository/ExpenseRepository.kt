import androidx.lifecycle.LiveData
import com.example.expensetrackerapp.roomdatabase.Expense
import com.example.expensetrackerapp.roomdatabase.ExpenseDao

class ExpenseRepository(private val dao: ExpenseDao) {

    val allExpenses: LiveData<List<Expense>> = dao.getAllExpenses()
    val totalBalance: LiveData<Double> = dao.getTotalBalance()
    val totalExpense: LiveData<Double> = dao.getTotalExpense()
    val totalIncome: LiveData<Double> = dao.getTotalIncome()

    suspend fun insert(expense: Expense) {
        dao.insertExpense(expense)
    }

    suspend fun delete(expense: Expense) {
        dao.deleteExpense(expense)
    }
}
