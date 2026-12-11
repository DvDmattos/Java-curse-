import java.util.Scanner;

public class Nota {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        float notaAluno = teclado.nextLine();

        if (notaAluno >= 6) {
            System.out.println("Aprovado");
        } else {
            System.out.println("Reprovado");
        }
    }
}
