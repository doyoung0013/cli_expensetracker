package ui

import domain.repository.TransactionRepository
import domain.service.TransactionService

class MenuView {

    private val inputView = InputView()
    private val repository = TransactionRepository()
    private val service = TransactionService(repository)

    fun start() {
        println("==============================")
        println("   💰 Kotlin Expense Tracker")
        println("==============================")

        while (true) {
            printMenu()

            print("👉 번호를 선택하세요: ")
            when (readln().trim()) {
                "1" -> addIncome()
                "2" -> addExpense()
                "3" -> showAll()
                "5" -> showBalance()
                "6" -> {
                    println("프로그램을 종료합니다.")
                    return
                }
                else -> println("⚠️ 잘못된 번호입니다.")
            }
            println()
        }
    }

    private fun addIncome() {
        println("\n[수입 추가]")
        val date = inputView.inputDate()
        val amount = inputView.inputAmount()
        val category = inputView.inputCategory()
        val memo = inputView.inputMemo()

        service.addIncome(date, amount, category, memo)
        println("✅ 수입이 추가되었습니다!")
    }

    private fun addExpense() {
        println("\n[지출 추가]")
        val date = inputView.inputDate()
        val amount = inputView.inputAmount()
        val category = inputView.inputCategory()
        val memo = inputView.inputMemo()

        service.addExpense(date, amount, category, memo)
        println("🛒 지출이 추가되었습니다!")
    }

    private fun showAll() {
        println("\n[전체 내역]")

        val list = service.getAllTransactions()
        if (list.isEmpty()) {
            println("조회할 내역이 없습니다.")
            return
        }

        for (t in list) {
            println("${t.date} | ${t.type} | ${t.amount}원 | ${t.category} | ${t.memo}")
        }
    }

    private fun showBalance() {
        val balance = service.getBalance()
        println("\n💵 현재 잔액: ${balance}원")
    }

    private fun printMenu() {
        println("[1] 수입 추가")
        println("[2] 지출 추가")
        println("[3] 전체 내역 보기")
        println("[5] 잔액 보기")
        println("[6] 종료")
        println("------------------------------")
    }
}
