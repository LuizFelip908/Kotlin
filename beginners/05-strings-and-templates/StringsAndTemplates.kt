// Beginner / Topic 05 - Strings and Templates
// Resposta da atividade: montar uma mensagem com interpolação.
// Commit: beginner topic 05

fun main() {
    val firstName = "Maria"
    val lastName = "Silva"
    val fullName = "$firstName $lastName"

    println("Nome completo: $fullName")
    println("Quantidade de caracteres: ${fullName.length}")
}
