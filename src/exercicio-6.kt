fun main() {

//    val numeros = listOf(1, 55, 5, 7)
//
//    var maiorNumero = 0
//
//    for (numero in numeros) {
//        if (numero > maiorNumero)
//            maiorNumero = numero
//    }
//    println(maiorNumero)
//}

//para numeros negativos:

val numeros = listOf(-3, -2, -1)

var maiorNumero = numeros [0]

for (numero in numeros) {
    if (numero > maiorNumero)
        maiorNumero = numero
}
println(maiorNumero)
}