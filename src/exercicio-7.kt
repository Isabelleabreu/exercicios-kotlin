fun main() {

    val numeros = listOf(1, 55, 5, 7)

    var maiorNumero = 0

    for (numero in numeros) {
        if (numero > maiorNumero)
            maiorNumero = numero
    }
    println(maiorNumero)
}
