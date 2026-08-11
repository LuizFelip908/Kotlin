// Intermediate / Topic 07 - Lambdas
// Resposta da atividade: usar lambda para transformar valores.

fun main() {
    val names = listOf("Ana", "Bruno", "Carla")
    val upperNames = names.map { it.uppercase() }

    println(upperNames)
}
