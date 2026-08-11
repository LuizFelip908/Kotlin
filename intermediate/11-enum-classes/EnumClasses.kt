// Intermediate / Topic 11 - Enum Classes
// Resposta da atividade: representar estados com enum class.

enum class Status {
    PENDING,
    RUNNING,
    DONE
}

fun main() {
    val currentStatus = Status.RUNNING
    println("Status atual: $currentStatus")
}
