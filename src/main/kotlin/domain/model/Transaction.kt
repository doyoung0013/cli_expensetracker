package domain.model

data class Transaction(
    val type: String,
    val date: String,
    val amount: Int,
    val category: String,
    val memo: String
)
