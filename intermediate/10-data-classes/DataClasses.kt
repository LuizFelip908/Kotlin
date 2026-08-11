// Intermediate / Topic 10 - Data Classes
// Resposta da atividade: usar data class para representar um ponto.
// Commit: intermediate topic 10
// Recomendação: usar data class para comparar valores de forma automática.

data class Point(val x: Int, val y: Int)

fun main() {
    val p1 = Point(2, 3)
    val p2 = Point(2, 3)

    println(p1 == p2)
    println(p1.copy(y = 5))
}
