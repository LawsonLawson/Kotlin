/**
 * Write a program that reads a string and prints that string, swapping the
 * first and last characters.
 */

fun swap(input: String?): String? {
    if (input == null || input.length <= 1) {
        return input
    }
    val firstChar: Char = input.first()
    val lastChar: Char = input.last()
    val middle = input.substring(1, input.length - 1)

    return "$lastChar$middle$firstChar"
}

fun main() {
    val input: String? = readlnOrNull()?.trim() ?: ""

    println(swap(input))
}
