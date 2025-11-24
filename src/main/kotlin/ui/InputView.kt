package ui

class InputView {

    fun inputDate(): String {
        print("날짜(YYYY-MM-DD): ")
        return readln().trim()
    }

    fun inputAmount(): Int {
        print("금액: ")
        return readln().trim().toIntOrNull() ?: -1
    }

    fun inputCategory(): String {
        print("카테고리: ")
        return readln().trim()
    }

    fun inputMemo(): String {
        print("메모: ")
        return readln().trim()
    }
}
