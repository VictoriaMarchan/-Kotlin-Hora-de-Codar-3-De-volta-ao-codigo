fun main(){
    print("Digite um valor N (maior que 0): ")
    val n = readLine()!!.toInt()

    for (i in 1.. n){
        print("$i ")
    }
}