// Intermediate / Topic 16 - Collections Advanced
// Resposta da atividade: agrupar valores com groupingBy.
// Commit: intermediate topic 16

fun main() {
    val words = listOf("kotlin", "java", "kotlin", "scala")
    val grouped = words.groupingBy { it }.eachCount()

    println(grouped)
}
