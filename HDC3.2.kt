fun main(){
    print("Digite o primeíro valor: ")
    val a = readLine()!!.toDouble()

    var b: Double
    do {
        print("Digite o segunto valor:")
        b = readLine()!!.toDouble()
    } while (b <= 0)

    println("Resultado da divisão: ${a / b}")
}