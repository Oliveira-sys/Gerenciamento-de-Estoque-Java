

public class TransacaoEstoque {

    String tipo;
    String produto;
    int quantidade;

    public void mostrar() {

        System.out.println(
                tipo + " - " +
                produto + " - " +
                quantidade + " unidades"
        );
    }
}