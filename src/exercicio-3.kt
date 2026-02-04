fun main() {
    val idade = 74

    when {
        idade in 0..11 -> println("Criança")
        idade in 12..17 -> println("Adolescente")
        idade  in 18..59 -> println("Adulto")
        idade >=60 -> println("Idoso")
        else -> println("Valor não identificado, passe um valor válido.")
    }
}
