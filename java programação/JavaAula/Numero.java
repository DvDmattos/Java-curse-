import java.util.Scanner;

public class Numero {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        int numeroInteiro = teclado.nextLine();

        if (numeroInteiro >= 0) {
                System.out.print("É um numero positivo!");
        } else {
                System.out.println("É um numero negativo!");
        }
    }
}
