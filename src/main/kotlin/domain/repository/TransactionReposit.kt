package domain.repository

import data.FileManager
import domain.model.Transaction

class TransactionRepository {

    private val fileManager = FileManager()
    private val transactions = mutableListOf<Transaction>()

    init {
        val loaded = fileManager.load()
        transactions.addAll(loaded)
    }

    fun add(transaction: Transaction) {
        transactions.add(transaction)
        fileManager.save(transactions)
    }

    fun findAll(): List<Transaction> {
        return transactions.toList()
    }
}
