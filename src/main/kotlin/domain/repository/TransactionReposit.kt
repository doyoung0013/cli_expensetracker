package domain.repository

import domain.model.Transaction

class TransactionRepository {

    private val transactions = mutableListOf<Transaction>()

    fun add(transaction: Transaction) {
        transactions.add(transaction)
    }

    fun findAll(): List<Transaction> {
        return transactions.toList()
    }
}
