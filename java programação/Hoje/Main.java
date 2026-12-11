public class Main {
    public static void main(String[] args) {
      
        Pessoa pessoa = new Pessoa();

     
        pessoa.setNome("Mariana Silva");
        pessoa.setIdade(28);
        pessoa.setAltura(1.65);

        
        System.out.println("Nome: " + pessoa.getNome());
        System.out.println("Idade: " + pessoa.getIdade() + " anos");
        System.out.println("Altura: " + pessoa.getAltura() + " m");
    }
}

