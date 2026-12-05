/**
 * This is a simple math calculator using `when`
 */

fun main() {
    val (input1, op, input2) = readln().split(" ")

    val a = input1.toDouble()
    val b = input2.toDouble()
    val operator = op.lowercase()

    when (operator) {
        "+", "plus" -> println(a + b)
        "-", "minus" -> println(a - b)
        "*", "multiplied by" -> println(a * b)
        "/", "divided by" -> println(a / b)
        "%", "modulo" -> println(a % b)
        else -> println("unknown/invalid operation")
    }
}
