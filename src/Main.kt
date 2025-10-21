import kotlin.random.Random

const val ALPHABET = "АБВГДЕЖЗИЙКЛМНОПРСТУФХЦЧШЩЪЫЬЭЮЯ"
const val N = ALPHABET.length // 33

fun main() {
    println("Введите исходное сообщение (только заглавные буквы А-Я):")
    var text = readLine()?.trim()?.uppercase() ?: ""
    text = text.filter { it in ALPHABET }

    if (text.isEmpty()) {
        println("Сообщение пустое или не содержит допустимых символов.")
        return
    }

    println("Введите ключ (только заглавные буквы А-Я):")
    var key = readLine()?.trim()?.uppercase() ?: ""
    key = key.filter { it in ALPHABET }
    if (key.isEmpty()) {
        println("Ключ пустой или недопустим.")
        return
    }

    println("Использовать типовую таблицу? (y/n)")
    val useStandard = readLine()?.trim()?.lowercase() == "y"

    val vigenereTable = if (useStandard) {
        generateStandardTable()
    } else {
        generateRandomTable()
    }

    val repeatedKey = buildString {
        repeat((text.length + key.length - 1) / key.length) {
            append(key)
        }
    }.substring(0, text.length)

    val encrypted = buildString {
        for (i in text.indices) {
            val char = text[i]
            val keyChar = repeatedKey[i]

            val col = ALPHABET.indexOf(char)

            val row = vigenereTable[0].indexOf(keyChar)

            if (col == -1 || row == -1) {
                append(char)
            } else {
                append(vigenereTable[row][col])
            }
        }
    }

    println("\nРезультат:")
    println("Текст: $text")
    println("Ключ:  $repeatedKey")
    println("Шифр:  $encrypted")

    println("\nТаблица Виженера:")
    vigenereTable.forEachIndexed { i, row ->
        println("${ALPHABET[i]}: $row")
    }
}

fun generateStandardTable(): List<String> {
    return (0 until N).map { shift ->
        buildString {
            for (i in 0 until N) {
                append(ALPHABET[(i + shift) % N])
            }
        }
    }
}

fun generateRandomTable(): List<String> {

    val firstRow = ALPHABET.toList().shuffled().joinToString("")

    val shifts = (0 until N).shuffled()

    return shifts.map { shift ->
        buildString {
            for (i in 0 until N) {
                append(firstRow[(i + shift) % N])
            }
        }
    }
}