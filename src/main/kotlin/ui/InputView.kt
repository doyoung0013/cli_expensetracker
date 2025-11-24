package ui

import util.Utils

class InputView {

    fun inputDate(): String {
        while (true) {
            print("날짜(YYYY-MM-DD): ")
            val value = readln().trim()

            if (Utils.isValidDate(value)) {
                return value
            }

            println("❗ 날짜 형식이 올바르지 않습니다. 예: 2025-11-24")
        }
    }

    fun inputAmount(): Int {
        while (true) {
            print("금액: ")
            val value = readln().trim()

            if (Utils.isValidAmount(value)) {
                return value.toInt()
            }

            println("❗ 금액은 0 이상의 숫자로 입력하세요.")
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
