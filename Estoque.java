import java.util.ArrayList;

public class Estoque {

    ArrayList<Produto> produtos = new ArrayList<>();
    ArrayList<TransacaoEstoque> historico = new ArrayList<>();

    public void adicionarProduto(Produto produto) {
        produtos.add(produto);
    }

    public void listarProdutos() {



        for (Produto p : produtos) {
            if(p.quantidade == 0){
                System.out.println("Estoque Vazio!");
                System.out.println(" ");
            }

            p.mostrarProduto();

            if (p.quantidade <= 5) {
                System.out.println("ALERTA: Estoque baixo!");
                System.out.println(" ");
            }

            System.out.println("------------------");
        }
    }

    public void removerProduto(String nome) {

        for (int i = 0; i < produtos.size(); i++) {

            if (produtos.get(i).nome.equalsIgnoreCase(nome)) {

                produtos.remove(i);
                                    
                System.out.println("Produto removido!");
                System.out.println(" ");
                return;
            }
        }

        System.out.println("Produto não encontrado.");
        System.out.println(" ");
    }

    public void atualizarProduto(String nome,
                                 double preco,
                                 int quantidade) {

        for (Produto p : produtos) {

            if (p.nome.equalsIgnoreCase(nome)) {

                p.preco = preco;
                p.quantidade = quantidade;

                System.out.println("Produto atualizado!");
                System.out.println(" ");
                return;
            }
        }
    }

    public void entrada(String nome, int qtd) {

        for (Produto p : produtos) {

            if (p.nome.equalsIgnoreCase(nome)) {

                p.quantidade += qtd;

                TransacaoEstoque t = new TransacaoEstoque();
                t.tipo = "Entrada";
                t.produto = nome;
                t.quantidade = qtd;

                historico.add(t);
                return;
            }
        }
    }

    public void saida(String nome, int qtd) {

        for (Produto p : produtos) {

            if (p.nome.equalsIgnoreCase(nome)) {

                if (p.quantidade >= qtd) {

                    p.quantidade -= qtd;

                    TransacaoEstoque t = new TransacaoEstoque();
                    t.tipo = "Saída";
                    t.produto = nome;
                    t.quantidade = qtd;

                    historico.add(t);
                }

                return;
            }
        }
    }

    public void mostrarHistorico() {

        for (TransacaoEstoque t : historico) {
            t.mostrar();
        }
    }
}