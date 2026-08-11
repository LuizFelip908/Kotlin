// Intermediate / Topic 12 - Sealed Classes
// Resposta da atividade: modelar diferentes resultados com sealed class.
// Commit: intermediate topic 12
// Recomendação: modelar resultados fechados para evitar estados inesperados.

sealed class Result {
    data class Success(val message: String) : Result()
    data class Error(val code: Int, val message: String) : Result()
}

fun main() {
    val result: Result = Result.Success("Operação concluída")

    when (result) {
        is Result.Success -> println(result.message)
        is Result.Error -> println("Erro ${result.code}: ${result.message}")
    }
}
