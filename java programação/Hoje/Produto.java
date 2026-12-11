/*Exercício 2 – Controle de estoque
Uma loja precisa controlar a quantidade de produtos disponíveis em seu estoque.

Crie uma classe Produto com os seguintes atributos privados:
- nome;
- preco;
- quantidadeEstoque.
Requisitos:
1. O preço não pode ser negativo.
2. A quantidade em estoque não pode ser negativa.
3. Caso alguém tente inserir um preço ou quantidade inválida, o valor não deverá ser atualizado.
4. Crie um método exibirProduto() para apresentar as informações cadastradas.
*/

public class Produto {
 
private String nome;
private int preco;
private int quantidadeEstoque;


public String getNome() {
    return nome;
}
public void setNome(String nome) {
    this.nome = nome;
}
public int getPreco() {
    return preco;
}
public void setPreco(int preco) {
    if (preco <= 0) {
        System.out.println("Valor negativo");
    } else {
    this.preco = preco;
    }
}
public int getQuantidadeEstoque() {
    return quantidadeEstoque;
}
public void setQuantidadeEstoque(int quantidadeEstoque) {
    if (quantidadeEstoque <= 0) {
        System.out.println("Valor invalido");
    } else {
    this.quantidadeEstoque = quantidadeEstoque;
    }
    
        
    }
}
void exibirProduto ()(

)
}