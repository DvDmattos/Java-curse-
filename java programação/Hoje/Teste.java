public class Teste {
    
    public static void main(String[] args) {
        Aluno aluno1 = new Aluno();
        aluno1.nome = "Joelma";
        aluno1.matricula = 10032008;
        aluno1.media = 10;

        
        Aluno aluno2 = new Aluno();
        aluno2.nome = "Valeria";
        aluno2.matricula = 27102006;
        aluno2.media = 8;

        System.out.println("Nome: " + aluno1.nome + "\n" + "Matricula: " + aluno1.matricula + "\n" + "Media: " + aluno1.media + "\n");
        System.out.println("Nome: " + aluno2.nome + "\n" + "Matricula: " + aluno2.matricula + "\n" + "Media: " + aluno2.media);

    }
}

/*
1. Aluno
Crie a classe Aluno com os atributos nome (String), matricula (int) e media (double). 
Na classe Teste, instancie dois alunos e exiba os dados de cada um com System.out.println.
*/