// Intermediate / Topic 10 - Data Classes
// Resposta da atividade: usar data class para representar um ponto.

data class Point(val x: Int, val y: Int)

fun main() {
    val p1 = Point(2, 3)
    val p2 = Point(2, 3)

    println(p1 == p2)
    println(p1.copy(y = 5))
}
