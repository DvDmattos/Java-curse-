public class Tabuada {


    public static void mostrarTabuada(int numero) {
        System.out.println("Tabuada do " + numero + ":");
        
        for (int i = 1; i <= 10; i++) {
            int resultado = numero * i;
            System.out.println(numero + " x " + i + " = " + resultado);
        }
    }

    public static void main(String[] args) {
        
        mostrarTabuada(5);
    }
}
