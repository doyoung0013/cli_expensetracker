package data

import domain.model.Transaction
import util.FileLoadException
import util.FileSaveException
import java.io.File

class FileManager(private val filePath: String = "transactions.json") {

    fun load(): List<Transaction> {
        try {
            val file = File(filePath)

            if (!file.exists()) {
                file.writeText("[]")
                return emptyList()
            }

            val text = file.readText().trim()
            if (text.isEmpty() || text == "[]") return emptyList()

            return parseJson(text)

        } catch (e: Exception) {
            throw FileLoadException("파일을 불러오는 중 오류 발생: ${e.message}")
        }
    }

    fun save(list: List<Transaction>) {
        try {
            val json = stringifyJson(list)
            File(filePath).writeText(json)
        } catch (e: Exception) {
            throw FileSaveException("파일 저장 실패: ${e.message}")
        }
    }

    private fun stringifyJson(list: List<Transaction>): String {
        val items = list.joinToString(",\n") { t ->
            """
            {
              "type": "${t.type}",
              "date": "${t.date}",
              "amount": ${t.amount},
              "category": "${t.category}",
              "memo": "${t.memo}"
            }
            """.trimIndent()
        }
        return "[\n$items\n]"
    }

    private fun parseJson(text: String): List<Transaction> {
        val items = text.removePrefix("[").removeSuffix("]")
            .split("},")
            .map { it.trim().trimEnd(',') + "}" }

        val list = mutableListOf<Transaction>()

        for (i in items) {
            if (i.length < 5) continue
            val map = i.removePrefix("{").removeSuffix("}")
                .split(",")
                .associate {
                    val parts = it.split(":")
                    val key = parts[0].trim().removeSurrounding("\"")
                    val value = parts[1].trim().removeSurrounding("\"")
                    key to value
                }

            list.add(
                Transaction(
                    type = map["type"] ?: "",
                    date = map["date"] ?: "",
                    amount = map["amount"]?.toIntOrNull() ?: 0,
                    category = map["category"] ?: "",
                    memo = map["memo"] ?: ""
                )
            )
        }

        return list
    }
}
