// Beginner / Topic 04 - Control Flow
// Resposta da atividade: usar if e when para classificar um número.
// Commit: beginner topic 04

fun main() {
    val score = 82

    val grade = when {
        score >= 90 -> "A"
        score >= 80 -> "B"
        score >= 70 -> "C"
        else -> "D"
    }

    println("Pontuação: $score -> Nota: $grade")
}
