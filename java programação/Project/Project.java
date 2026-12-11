import java.util.Scanner;
import java.util.ArrayList;
public class Project {


    public static void main(String[] args) {
        
        String comida1 = "Hambúrguer";
        String comida2 = "Pizza";
        String comida3 = "Salada";
        String comida4 = "Refrigerante";
        String comida5 = "Suco natural";
        String comida6 = "Sobremesa";
        int preco1 = 28;
        int preco2 = 45;
        int preco3 = 25;
        int preco4 = 8;
        int preco5 = 10;
        int preco6 = 15;
        

        System.out.println("Cardápio:\r\n" + //
                        "- 1# Hambúrguer: R$ 28,00.\r\n" + //
                        "- 2# Pizza: R$ 45,00.\r\n" + //
                        "- 3# Salada: R$ 25,00.\r\n" + //
                        "- 4# Refrigerante: R$ 8,00.\r\n" + //
                        "- 5# Suco natural: R$ 10,00.\r\n" + //
                        "- 6# Sobremesa: R$ 15,00.");

            Scanner info = new Scanner(System.in);

            System.out.print("informe seu 1º pedido, use o numero de referencia 1#:");
            String item1 = info.nextLine();

            System.out.print("informe seu 2º pedido,use o numero de referencia 1#:");
            String item2 = info.nextLine();

            System.out.print("informe seu 3º pedido,use o numero de referencia 1#:");
            String item3 = info.nextLine();

            preco1+,preco2+,preco3 = total

            System.out.print("Seu pedido:\r\n" + //
                            "1#", + item1
                            "2#", + item2
                            "3#", + item3
                            
             total
                            

            

            

        /*tenho varios itens - quero criar uma lista com esses itens/ variaveis
        some todos os itens da lista = valor total do pedido 
        String produtos[]={item1, item2, item3};

        .equalsIgnoreCase("") ---- ignorar caracteres 
        */
    
    
    }
}









/*
8. RESTAURANTE
Sistema de fechamento de pedidos

O restaurante deseja desenvolver um programa para registrar os pedidos realizados durante o expediente e calcular automaticamente os valores cobrados de cada mesa.

Para cada pedido, deverá apresentar um menu de opções de pratos e bebidas, permitindo que o cliente escolha os produtos e suas respectivas quantidades.

Cardápio:
- Hambúrguer: R$ 28,00.
- Pizza: R$ 45,00.
- Salada: R$ 25,00.
- Refrigerante: R$ 8,00.
- Suco natural: R$ 10,00.
- Sobremesa: R$ 15,00.

Regras de negócio:
- O programa deverá calcular o valor total dos produtos escolhidos.
- Pedidos acima de R$ 200,00 recebem 10% de desconto.
- Após a aplicação do desconto, será cobrada uma taxa de serviço de 10%.
- O programa deverá solicitar a quantidade de pessoas na mesa e dividir o valor final igualmente entre elas.
- O cliente deverá informar a forma de pagamento: dinheiro ou cartão.

Ao final, apresente:
- Os produtos e as quantidades escolhidas em cada pedido.
- O valor total antes do desconto.
- O desconto aplicado e a taxa de serviço.
- O valor final do pedido e o valor individual por pessoa.
- A quantidade de pedidos que receberam desconto.

 */