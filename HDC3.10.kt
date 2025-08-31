fun main(){
    var dentro = 0
    var fora = 0
    for (i in 1..10){
        print("Digite o valor $i: ")
        val valor = readLine()!!.toInt()

        if (valor in 24..42){
            dentro++
        } else {
            fora++
        }
    }

    println("Valores dentro do intervalo[24,42]: $dentro")
    println("Valores fora do intervalo: $fora")

}