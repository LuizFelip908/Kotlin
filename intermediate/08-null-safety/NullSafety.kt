// Intermediate / Topic 08 - Null Safety
// Resposta da atividade: tratar valores nulos de forma segura.
// Commit: intermediate topic 08

fun main() {
    val nullableName: String? = null
    val safeName = nullableName ?: "Visitante"

    println("Olá, $safeName")
}
