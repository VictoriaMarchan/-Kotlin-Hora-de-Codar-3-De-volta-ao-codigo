fun main(){
    var aprovados = 0

    do {
        print("Digite a primeira nota: ")
        val n1 = readLine()!!.toDouble()
        print("Digite a segunda nota:")
        val n2 = readLine()!!.toDouble()

        val media = ( n1 + n2) / 2
        println("Média final: $media")

        if (media >= 9.5){
            println("Aluno aprovado! ")
            aprovados ++
        } else {
            println("Aluno reprovado!")
        }

        print("Calcular a média de outro aluno? (S/N): ")
        val resposta = readLine()!!.trim().uppercase()

    } while (resposta == "S")
    println("Quantidade de alunos aprovados: $aprovados")
}