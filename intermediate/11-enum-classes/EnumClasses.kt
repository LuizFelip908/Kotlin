// Intermediate / Topic 11 - Enum Classes
// Resposta da atividade: representar estados com enum class.
// Commit: intermediate topic 11
// Recomendação: usar enum para representar estados fixos do domínio.

enum class Status {
    PENDING,
    RUNNING,
    DONE
}

fun main() {
    val currentStatus = Status.RUNNING
    println("Status atual: $currentStatus")
}
