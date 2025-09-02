import java.io.File


//exercicio 01

fun lerIdade(){

    val idade = readln();

    try{
        idade.toInt();

        println("O usuário tem: ${idade} anos");
    }catch (e: NumberFormatException){
        println("O formato inserido é invalido, insira um numero de idade");
    }
}


//exercicio 02


fun calcularMedia(notas:List<Int>){
    var sum = 0;

    try{
        if(notas.isEmpty()){
            throw IllegalArgumentException("A lista de notas não pode estar vazia.");
        }

        for(nota in notas){
            sum += nota;
        }

        var media = sum / notas.size;
        println(media);

    } catch(e:Exception){
        println(e.message)
    } catch(e: ArithmeticException){
        println(e.message)
    }



}


//Exercicio 03

class SenhaInvalidaException(message:String): IllegalArgumentException(message)

fun validarSenha(senha:String){
    if(senha.length < 8 && !senha.contains("123456789")) throw SenhaInvalidaException("Senha invalida!")

    println(senha)
}


//Exercicio 04


fun lerDadosDoArquivo(caminho: String): Map<String, String>? {
    return runCatching {
        File(caminho).readLines().map { linha ->
                val partes = linha.split(":")
                partes[0] to partes[1]
            }.toMap()

    }.getOrNull()
}



fun main(args: Array<String>){
    var notasVazias = listOf<Int>();
    var notas = listOf(8, 7, 9, 6);

    //lerIdade();
    //calcularMedia(notas)


//    try {
//        validarSenha("matheus1");
//    }catch (e: Exception){
//        println(e.message)
//    }


    val dadosValidos = lerDadosDoArquivo("dados.txt")
    println("Arquivo válido: $dadosValidos")

    // Caminho inválido
    val dadosInvalidos = lerDadosDoArquivo("nao_existe.txt")
    println("Arquivo inválido: $dadosInvalidos")
}
