

import java.util.Scanner;
import java.util.ArrayList;

public class project01 {

    public static void main(String[] args) {
        
        String comida1 = "Hambúrguer";
        String comida2 = "Pizza";
        String comida3 = "Salada";
        String comida4 = "Refrigerante";
        String comida5 = "Suco natural";
        String comida6 = "Sobremesa";
        double preco1 = 28;
        double preco2 = 45;
        double preco3 = 25;
        double preco4 = 8;
        double preco5 = 10;
        double preco6 = 15;
       int contador = 1;
       double valorTotal = 0;
       double desconto = 0;
       double valorFinal = 0;
       

    ArrayList<String> listaPedidos = new ArrayList<>();


        Scanner info = new Scanner(System.in);
        while (contador != 0) {
        System.out.println("Cardápio:\r\n" + //
                        "- 1# Hambúrguer: R$ 28,00.\r\n" + //
                        "- 2# Pizza: R$ 45,00.\r\n" + //
                        "- 3# Salada: R$ 25,00.\r\n" + //
                        "- 4# Refrigerante: R$ 8,00.\r\n" + //
                        "- 5# Suco natural: R$ 10,00.\r\n" + //
                        "- 6# Sobremesa: R$ 15,00.\r\n" + //
                        "- 0# Finalizar pedido.\r\n" + //
                        "------------------------------");
                    

                System.out.print("informe seu " + contador++ + "º pedido, use o numero de referencia N#:");
                String item1 = info.nextLine();
            
                if (item1.equalsIgnoreCase("1")) {
                    System.out.println("Qual a quantidade de " + comida1 + " que deseja?");
                    int qtd = Integer.parseInt(info.nextLine());

                    System.out.println("Você escolheu " + qtd + " " + comida1 + " no valor de R$" + preco1 + "\n");
                    listaPedidos.add(comida1 + " - R$ " + preco1 * qtd); // Guarda na lista
                    valorTotal = valorTotal + (preco1 * qtd);              // Soma o valor

                    /*------------------------------------------------------------------------------------------ */

                } else if (item1.equalsIgnoreCase("2")) {
                    System.out.println("Qual a quantidade de " + comida2 + " que deseja?");
                    int qtd = Integer.parseInt(info.nextLine());

                    System.out.println("Você escolheu " + qtd + " " + comida2 + " no valor de R$" + preco2 + "\n");
                    listaPedidos.add(comida2 + " - R$ " + preco2 * qtd);
                    valorTotal = valorTotal + (preco2 * qtd);
                    /*------------------------------------------------------------------------------------------ */

                } else if (item1.equalsIgnoreCase("3")) {
                    System.out.println("Qual a quantidade de " + comida3 + " que deseja?");
                    int qtd = Integer.parseInt(info.nextLine());

                    System.out.println("Você escolheu " + qtd + " " + comida3 + " no valor de R$" + preco3 + "\n");
                    listaPedidos.add(comida3 + " - R$ " + preco3 * qtd);
                    valorTotal = valorTotal + (preco3 * qtd);   
                    /*------------------------------------------------------------------------------------------ */

                } else if (item1.equalsIgnoreCase("4")) {
                    System.out.println("Qual a quantidade de " + comida4 + " que deseja?");
                    int qtd = Integer.parseInt(info.nextLine());

                    System.out.println("Você escolheu " + qtd + " " + comida4 + " no valor de R$" + preco4 + "\n");
                    listaPedidos.add(comida4 + " - R$ " + preco4 * qtd);
                    valorTotal = valorTotal + (preco4 * qtd);
                    /*------------------------------------------------------------------------------------------ */

                } else if (item1.equalsIgnoreCase("5")) {
                    System.out.println("Qual a quantidade de " + comida5 + " que deseja?");
                    int qtd = Integer.parseInt(info.nextLine());

                    System.out.println("Você escolheu " + qtd + " " + comida5 + " no valor de R$" + preco5 + "\n");
                    listaPedidos.add(comida5 + " - R$ " + preco5 * qtd);
                    valorTotal = valorTotal + (preco5 * qtd);
                    /*------------------------------------------------------------------------------------------ */

                } else if (item1.equalsIgnoreCase("6")) {
                    System.out.println("Qual a quantidade de " + comida6 + " que deseja?");
                    int qtd = Integer.parseInt(info.nextLine());

                    System.out.println("Você escolheu " + qtd + " " + comida6 + " no valor de R$" + preco6 + "\n");
                    listaPedidos.add(comida6 + " - R$ " + preco6 * qtd);
                    valorTotal = valorTotal + (preco6 * qtd);
                    /*------------------------------------------------------------------------------------------ */

                } else if (item1.equalsIgnoreCase("0")) {
                    System.out.println("Pedido finalizado" + "\r\n"+ //
                        "------------------------------");
                    System.out.println("Itens pedidos: " + listaPedidos);
                    System.out.println("Valor total: R$ " + valorTotal + "\n");
                    contador = 0;
                    break;
                } else {
                    System.out.println("Opção inválida, tente novamente." + "\n");
                    contador --;
            
                }
                System.out.println("Itens pedidos: " + listaPedidos);
                System.out.println("Valor total: R$ " + valorTotal + "\n");
                
            }
                
                if  (valorTotal > 200) {
                    desconto = valorTotal * 0.10;
                    double valorComDesconto = valorTotal - desconto; /* Valor total com desconto aplicado*/
                    valorFinal = valorComDesconto + (valorComDesconto * 0.10);
                    System.out.println("Desconto aplicado: R$ " + desconto);
                    System.out.println("Valor total com desconto aplicado: R$ " + valorComDesconto);
                    System.out.printf("Taxa de serviço: R$ %.2f\n", valorComDesconto * 0.10);
                    System.out.println("Valor final do pedido: R$ " + (valorComDesconto + (valorComDesconto * 0.10)) + "\n");
                    
                } else {
                    valorFinal = valorTotal + (valorTotal * 0.10);
                    System.out.println("Não houve desconto aplicado.");
                    System.out.println("Valor total: R$ " + valorTotal + "\n"); 
                    System.out.printf("Taxa de serviço: R$ %.2f\n", valorTotal * 0.10);
                    System.out.printf("Valor final do pedido: R$ %.2f\n", (valorTotal + (valorTotal * 0.10)) + "\n");
                }
                
                    System.out.print("Informe a quantidade de pessoas na mesa: ");
                    int qtdPessoas = Integer.parseInt(info.nextLine());
                    double valorIndividual = valorFinal / qtdPessoas;
                    System.out.printf("Valor individual por pessoa: R$ %.2f\n", valorIndividual);

                    System.out.print("Informe a forma de pagamento (Dinheiro ou Cartão): ");
                    String formaPagamento = info.nextLine();
                    formaPagamento.equals(formaPagamento);
                    System.out.println("Forma de pagamento escolhida: " + formaPagamento);
                    System.out.println("Obrigado por utilizar nosso sistema de pedidos! Tenha um ótimo dia!");
            }
        
        }



/*
 * tenho varios itens - quero criar uma lista com esses itens/ variaveis
 * some todos os itens da lista = valor total do pedido
 * String produtos[]={item1, item2, item3};
 * .equalsIgnoreCase("") ---- ignorar caracteres
 */

/*
 * 8. RESTAURANTE
 * Sistema de fechamento de pedidos
 * 
 * O restaurante deseja desenvolver um programa para registrar os pedidos
 * realizados durante o expediente e calcular automaticamente os valores
 * cobrados de cada mesa.
 * 
 * Para cada pedido, deverá apresentar um menu de opções de pratos e bebidas,
 * permitindo que o cliente escolha os produtos e suas respectivas quantidades.
 * 
 * Cardápio:
 * - Hambúrguer: R$ 28,00.
 * - Pizza: R$ 45,00.
 * - Salada: R$ 25,00.
 * - Refrigerante: R$ 8,00.
 * - Suco natural: R$ 10,00.
 * - Sobremesa: R$ 15,00.
 * 
 * Regras de negócio:
 * - O programa deverá calcular o valor total dos produtos escolhidos.
 * - Pedidos acima de R$ 200,00 recebem 10% de desconto.
 * - Após a aplicação do desconto, será cobrada uma taxa de serviço de 10%.
 * - O programa deverá solicitar a quantidade de pessoas na mesa e dividir o
 * valor final igualmente entre elas.
 * - O cliente deverá informar a forma de pagamento: dinheiro ou cartão.
 * 
 * Ao final, apresente:
 * - Os produtos e as quantidades escolhidas em cada pedido.
 * - O valor total antes do desconto.
 * - O desconto aplicado e a taxa de serviço.
 * - O valor final do pedido e o valor individual por pessoa.
 * - A quantidade de pedidos que receberam desconto.
 * 
 */