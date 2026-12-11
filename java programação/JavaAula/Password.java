
import java.util.Scanner;

public class Password {
    public static void main(String[] args) {
        // Cria o objeto Scanner para ler o que o usuário digitar
        Scanner scanner = new Scanner(System.in);

        // 1. Cria a variável senha com o valor "java123"
        String senha = "java123";

        // 2. Pede ao usuário para digitar uma senha
        System.out.print("Digite a senha: ");
        String senhaDigitada = scanner.nextLine();

        // 3. Compara a senha digitada com a senha cadastrada
        if (senhaDigitada.equals(senha)) {
            System.out.println("Acesso permitido!");
        } else {
            System.out.println("Senha incorreta!");
        }

        // Fecha o scanner
        scanner.close();
    }
}
