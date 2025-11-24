package util

object Utils {

    fun isValidDate(value: String): Boolean {
        if (value.length != 10) return false
        if (value[4] != '-' || value[7] != '-') return false

        val year = value.substring(0, 4).toIntOrNull() ?: return false
        val month = value.substring(5, 7).toIntOrNull() ?: return false
        val day = value.substring(8, 10).toIntOrNull() ?: return false

        if (month !in 1..12) return false
        if (day !in 1..31) return false

        return year > 0
    }

    fun isValidAmount(value: String): Boolean {
        val num = value.toIntOrNull() ?: return false
        return num >= 0
    }
}
