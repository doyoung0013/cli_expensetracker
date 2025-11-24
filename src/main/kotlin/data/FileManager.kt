package data

import domain.model.Transaction
import java.io.File

class FileManager(private val filePath: String = "transactions.json") {

    fun load(): List<Transaction> {
        val file = File(filePath)

        if (!file.exists()) {
            file.writeText("[]")
            return emptyList()
        }

        val text = file.readText().trim()
        if (text.isEmpty() || text == "[]") return emptyList()

        val list = mutableListOf<Transaction>()
        val items = text.removePrefix("[").removeSuffix("]")
            .split("},")
            .map { it.trim().trimEnd(',') + "}" }

        for (item in items) {
            if (item.length < 5) continue

            val map = jsonToMap(item)
            val t = Transaction(
                type = map["type"] ?: "",
                date = map["date"] ?: "",
                amount = map["amount"]?.toIntOrNull() ?: 0,
                category = map["category"] ?: "",
                memo = map["memo"] ?: ""
            )
            list.add(t)
        }
        return list
    }

    fun save(list: List<Transaction>) {
        val jsonItems = list.joinToString(",\n") { t ->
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

        val json = "[\n$jsonItems\n]"
        File(filePath).writeText(json)
    }

    private fun jsonToMap(json: String): Map<String, String> {
        val result = mutableMapOf<String, String>()
        val cleaned = json.removePrefix("{").removeSuffix("}")

        val pairs = cleaned.split(",")
        for (p in pairs) {
            val parts = p.split(":")
            if (parts.size < 2) continue

            val key = parts[0].trim().removeSurrounding("\"")
            val value = parts[1].trim().removeSurrounding("\"")
            result[key] = value
        }
        return result
    }
}
