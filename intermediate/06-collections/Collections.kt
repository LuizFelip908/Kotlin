// Intermediate / Topic 06 - Collections
// Resposta da atividade: criar e iterar uma lista com filtro.
// Commit: intermediate topic 06

fun main() {
    val numbers = listOf(1, 2, 3, 4, 5, 6)
    val evenNumbers = numbers.filter { it % 2 == 0 }

    println("Números pares: $evenNumbers")
}
