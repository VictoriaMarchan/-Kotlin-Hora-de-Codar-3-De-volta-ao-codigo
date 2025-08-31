fun main(){
    print("Digite o primeíro número: ")
    val a = readLine()!!.toInt()
    print("Digite o segundo número:")
    val b = readLine()!!.toInt()

    val soma = (a..b).sum()
    val quantidade = ( b - a ) + 1
    val media = soma.toDouble() / quantidade

    println("A média dos números entre $a e $b é $media")
}