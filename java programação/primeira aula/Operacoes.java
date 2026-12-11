import java.util.Scanner;

public class Operacoes {
    public st   
        String nome;
        int idade;
        String cidade;
        
        Scanner teclado = new Scanner(System.in);

        System.out.println("Informe o seu nome:");
        nome = teclado.nextLine();

        System.out.println("Informe a sua idade:");
        idade = teclado.nextInt();

        System.out.println("Informe a sua cidade Natal:");
        cidade = teclado.next();

        System.out.println("Seja bem vindo(a)" + nome);
        System.out.println("Você tem " + idade +" anos");
        System.out.println("Você mora em " + cidade);

        teclado.close();
    }
}
