fun main() {
    val time = readln().toInt()
    val workTime = 9..18
    val lunchTime = 13..14
    val range = time in workTime && time !in lunchTime
    println(range)
}
