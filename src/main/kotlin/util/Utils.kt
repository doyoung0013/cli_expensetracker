package util

object Utils {

    fun validateDate(value: String) {
        if (value.length != 10) throw InvalidDateException("날짜 길이가 잘못됨")
        if (value[4] != '-' || value[7] != '-') throw InvalidDateException("날짜 구분자 오류")

        val year = value.substring(0, 4).toIntOrNull() ?: throw InvalidDateException("연도 오류")
        val month = value.substring(5, 7).toIntOrNull() ?: throw InvalidDateException("월 오류")
        val day = value.substring(8, 10).toIntOrNull() ?: throw InvalidDateException("일 오류")

        if (month !in 1..12) throw InvalidDateException("월 범위 오류")
        if (day !in 1..31) throw InvalidDateException("일 범위 오류")
        if (year <= 0) throw InvalidDateException("연도 범위 오류")
    }

    fun validateAmount(value: String) {
        val n = value.toIntOrNull() ?: throw InvalidAmountException("숫자가 아님")
        if (n < 0) throw InvalidAmountException("음수 금액 불가")
    }
}
