// Beginner / Topic 03 - Functions
// Resposta da atividade: definir uma função com parâmetro opcional e retorno.
// Commit: beginner topic 03

fun greetUser(name: String, greeting: String = "Olá") {
    println("$greeting, $name!")
}

fun main() {
    greetUser("Ana")
    greetUser("Bruno", "Oi")
}
