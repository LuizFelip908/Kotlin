// Intermediate / Topic 13 - Generics
// Resposta da atividade: criar uma função genérica para imprimir qualquer tipo.
// Commit: intermediate topic 13

fun <T> printValue(value: T) {
    println(value)
}

fun main() {
    printValue(42)
    printValue("Kotlin")
}
