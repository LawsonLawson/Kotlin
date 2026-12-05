/**
 * The program below reads three integer numbers a, b, and c, and then tries
 * to determine how to calculate c using a and b. If there are many ways to
 * calculate c, it will print only the first one.
 */

fun main() {
    val (var1, var2, var3) = readln().split(" ")

    val a = var1.toDouble()
    val b = var2.toDouble()
    val c = var3.toDouble()

    println(when (c) {
        a + b -> "$c equals $a plus $b"
        a - b -> "$c equals $a minus $b"
        a * b -> "$c equals $a times $b"
        a / b -> "$c equals $a divided by $b"
        a % b -> "$c is the remainder when you divide $a by $b"
        else -> "Sorry, I do not know how to calculate for $c"
    })
}
