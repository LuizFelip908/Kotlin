// Intermediate / Topic 09 - Classes and Objects
// Resposta da atividade: criar uma classe simples com propriedades e método.
// Commit: intermediate topic 09

class Person(val name: String, var age: Int) {
    fun introduce() {
        println("Meu nome é $name e eu tenho $age anos.")
    }
}

fun main() {
    val person = Person("Lúcia", 28)
    person.introduce()
}
