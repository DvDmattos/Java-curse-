
    public class CalculadoraDesconto {

   
    public static double calcularDesconto(double valorCompra) {
        if (valorCompra > 200.0) {
            double desconto = valorCompra * 0.15; 
            return valorCompra - desconto;     
        }
        
        
        return valorCompra;
    }

    public static void main(String[] args) {
        double compra1 = 250.00;
        double compra2 = 150.00;

        System.out.printf("Valor final (Compra 1): R$ %.2f%n", calcularDesconto(compra1)); 
        System.out.printf("Valor final (Compra 2): R$ %.2f%n", calcularDesconto(compra2)); 
    }
}

/* Calculadora de desconto: crie um método chamado calcularDesconto() que receba o valor de uma compra.
Compras acima de R$ 200 recebem 15% de desconto. 
O método deverá retornar o valor final da compra.

 */