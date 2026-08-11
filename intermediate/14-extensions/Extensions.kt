// Intermediate / Topic 14 - Extensions
// Resposta da atividade: estender String com uma função utilitária.
// Commit: intermediate topic 14

fun String.removeWhitespace(): String = this.replace(" ", "")

fun main() {
    val text = "Kotlin Tour"
    println(text.removeWhitespace())
}
