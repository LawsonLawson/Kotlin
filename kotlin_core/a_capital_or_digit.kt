fun main() {
    val ch = readln().first()
    val isCapitalOrDigit = ch.isUpperCase() || ch in '1'..'9'
    println(isCapitalOrDigit)
}
