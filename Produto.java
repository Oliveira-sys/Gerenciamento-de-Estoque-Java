
public class Produto {

    String nome;
    String descricao;
    double preco;
    int quantidade;
 

    public void mostrarProduto() {
        
        System.out.println(" ");
        System.out.println("Nome: " + nome);
        System.out.println("Descrição: " + descricao);
        System.out.println("Preço: R$ " + preco);
        System.out.println("Quantidade: " + quantidade);
        System.out.println(" ");
  
    } 
}
