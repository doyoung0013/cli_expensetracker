package ui

import util.Utils
import util.InvalidDateException
import util.InvalidAmountException

class InputView {

    fun inputDate(): String {
        while (true) {
            print("날짜(YYYY-MM-DD): ")
            val value = readln().trim()

            try {
                Utils.validateDate(value)
                return value
            } catch (e: InvalidDateException) {
                println("❗ 잘못된 날짜 형식입니다. 다시 입력하세요. (${e.message})")
            }
        }
    }

    fun inputAmount(): Int {
        while (true) {
            print("금액: ")
            val value = readln().trim()

            try {
                Utils.validateAmount(value)
                return value.toInt()
            } catch (e: InvalidAmountException) {
                println("❗ 금액 입력 오류: ${e.message}")
            }
        }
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
