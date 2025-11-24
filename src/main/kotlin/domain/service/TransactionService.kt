package domain.service

import domain.model.Transaction
import domain.repository.TransactionRepository

class TransactionService(
    private val repository: TransactionRepository
) {

    fun addIncome(date: String, amount: Int, category: String, memo: String) {
        val transaction = Transaction(
            type = "income",
            date = date,
            amount = amount,
            category = category,
            memo = memo
        )
        repository.add(transaction)
    }

    fun addExpense(date: String, amount: Int, category: String, memo: String) {
        val transaction = Transaction(
            type = "expense",
            date = date,
            amount = amount,
            category = category,
            memo = memo
        )
        repository.add(transaction)
    }

    fun getAllTransactions(): List<Transaction> {
        return repository.findAll()
    }

    fun getBalance(): Int {
        val list = repository.findAll()
        var income = 0
        var expense = 0

        for (t in list) {
            if (t.type == "income") income += t.amount
            else expense += t.amount
        }
        return income - expense
    }
}
