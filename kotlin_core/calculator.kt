/**
 * This is a simple math calculator using `when`
 */

fun main() {
    val (input1, operator, input2) = readln().split(" ")

    val a = input1.toDouble()
    val b = input2.toDouble()

    when (operator) {
        "+" -> println(a + b)
        "-" -> println(a - b)
        "*" -> println(a * b)
        "/" -> println(a / b)
        "%" -> println(a % b)
        else -> println("unknown/invalid operation")
    }
}
