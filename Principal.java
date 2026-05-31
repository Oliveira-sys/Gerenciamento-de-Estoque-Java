
import java.util.Scanner;

public class Principal {

    public static void main(String[] args) {

        Scanner lerEntrada = new Scanner(System.in);
        Estoque estoque = new Estoque();
        int opcao;
        String continuarCadastro;

        do {

            System.out.println("======= Estoque Unipê ======");
            System.out.println(" ");
            System.out.println("=== MENU ===");
            System.out.println("1 - Adicionar Produto");
            System.out.println("2 - Remover Produto");
            System.out.println("3 - Atualizar Produto");
            System.out.println("4 - Listar Produtos");
            System.out.println("5 - Entrada de Estoque");
            System.out.println("6 - Saída de Estoque");
            System.out.println("7 - Histórico");
            System.out.println("0 - Sair");
            System.out.println(" ");
            System.out.println("Oque deseja: ");

            opcao = lerEntrada.nextInt();
            lerEntrada.nextLine();

            switch (opcao) {

                case 1:

                    do {

                        System.out.println("=== Cadastro de Produto ===");

                        Produto produto = new Produto();

                        System.out.print("Nome: ");
                        produto.nome = lerEntrada.nextLine();

                        System.out.print("Descrição: ");
                        produto.descricao = lerEntrada.nextLine();

                        System.out.print("Preço: ");
                        produto.preco = lerEntrada.nextDouble();

                        System.out.print("Quantidade: ");
                        produto.quantidade = lerEntrada.nextInt();
                        lerEntrada.nextLine();

                        estoque.adicionarProduto(produto);

                        System.out.println("\nProduto cadastrado com sucesso!");
                        System.out.println(" ");

                        System.out.print("Deseja cadastrar outro produto? (S/N): ");
                        continuarCadastro = lerEntrada.nextLine();

                        System.out.println(" ");
                } while (continuarCadastro.equalsIgnoreCase("S"));

                    break;

                case 2:
                    do{
                        System.out.println("===== Remover Produto =====");
                        System.out.println(" ");
                    
                        System.out.print("Nome do produto: ");
                        estoque.removerProduto(lerEntrada.nextLine());

                        System.out.println("\nProduto removido com sucesso!");
                        System.out.println(" ");

                        System.out.print("Deseja remover outro produto? (S/N): ");
                        continuarCadastro = lerEntrada.nextLine();

                        System.out.println(" ");

                    } while (continuarCadastro.equalsIgnoreCase("S"));

                    break;

                case 3:
                    do{
                        System.out.println("====== Atualizar Produto ======");
                        System.out.println(" ");

                        System.out.print("Nome do produto: ");
                        String nome = lerEntrada.nextLine();

                        System.out.print("Novo preço: ");
                        double preco = lerEntrada.nextDouble();

                        System.out.print("Nova quantidade: ");
                        int quantidade = lerEntrada.nextInt();
                        System.out.println(" ");
                        estoque.atualizarProduto(nome, preco, quantidade);

                        System.out.println("\nProduto atualizado com sucesso!");
                        System.out.println(" ");

                        System.out.print("Deseja atualizar outro produto? (S/N): ");
                        continuarCadastro = lerEntrada.nextLine();
                        System.out.println(" ");
                    } while (continuarCadastro.equalsIgnoreCase("S"));

                    break;

                case 4:
                    estoque.listarProdutos();
                    System.out.println(" ");
                    break;

                case 5:
                    do{

                        System.out.println("====== Entrada de Produto =======");
                        System.out.print("Produto: ");
                        String produtoEntrada = lerEntrada.nextLine();

                        System.out.print("Quantidade: ");
                        int qtdEntrada = lerEntrada.nextInt();

                        estoque.entrada(produtoEntrada, qtdEntrada);

                        System.out.println("\nEntrada realizada com sucesso!");
                        System.out.println(" ");

                        System.out.print("Deseja dar entrada em outro produto? (S/N): ");
                        continuarCadastro = lerEntrada.nextLine();
                        System.out.println(" ");

                    }  while (continuarCadastro.equalsIgnoreCase("S"));
                    break;

                case 6:
                    
                    do{
                        System.out.println("======= Saida de produto em Estoque ======");
                        System.out.println(" ");

                        System.out.print("Produto: ");
                        String produtoSaida = lerEntrada.nextLine();

                        System.out.print("Quantidade: ");
                        int qtdSaida = lerEntrada.nextInt();

                        estoque.saida(produtoSaida, qtdSaida);

                        System.out.println("\nProduto Retirado com sucesso!");
                        System.out.println(" ");

                        System.out.print("Deseja Retirar outro produto? (S/N): ");
                        continuarCadastro = lerEntrada.nextLine();
                        System.out.println(" ");

                    } while (continuarCadastro.equalsIgnoreCase("S"));

                    break;

                case 7:
                    estoque.mostrarHistorico();
                    System.out.println(" ");
                    break;

                case 0:
                    System.out.println("Sistema encerrado.");
                    System.out.println(" ");
                    break;
            }

        } while (opcao != 0);

        lerEntrada.close();
    }
}