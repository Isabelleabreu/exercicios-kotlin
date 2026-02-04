fun main() {

    val numeros = listOf(5, 5, 5)

    var somaNumeros = 0

    for (numero in numeros) {
        somaNumeros += numero
    }

    println(somaNumeros)

    // pq foi utilizado o for? pq é uma estrutura de repetição, algo que se repete varias vezes, o processo
    //de somar um a um
}