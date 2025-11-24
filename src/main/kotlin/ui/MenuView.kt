package ui

class MenuView {

    private val inputView = InputView()

    fun start() {
        println("==============================")
        println("   💰 Kotlin Expense Tracker")
        println("==============================")

        while (true) {
            printMenu()

            print("👉 번호를 선택하세요: ")
            when (readln().trim()) {
                "6" -> {
                    println("프로그램을 종료합니다.")
                    return
                }
                else -> {
                    println("⚠️ 아직 구현되지 않은 기능입니다.")
                }
            }

            println()
        }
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
