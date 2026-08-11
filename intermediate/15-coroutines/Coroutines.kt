// Intermediate / Topic 15 - Coroutines
// Resposta da atividade: simular uma operação assíncrona com coroutines.

import kotlinx.coroutines.*

fun main() = runBlocking {
    launch {
        delay(1000)
        println("Tarefa concluída")
    }
    println("Aguardando...")
}
