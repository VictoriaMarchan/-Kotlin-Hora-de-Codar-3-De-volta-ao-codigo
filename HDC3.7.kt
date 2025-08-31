fun main(){
    val notas = mutableListOf<Double>()

    for (i in 1..6){
        var nota: Double
        do {
            print("Digite a nota $i (0 a 10): ")
            nota = readLine()!!.toDouble()
        } while (nota !in 0.0..10.0)
        notas.add(nota)
    }
    val media = notas.average()
    println("Média do aluno: $media")
}