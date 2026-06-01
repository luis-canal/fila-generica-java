public class Main {
    public static void main(String[] args) {
        Fila<Cliente> filaClientes = new Fila<>();
        testarFila("=== Fila de Clientes ===", filaClientes,
                new Cliente("Maria", "123.456.789-00"),
                new Cliente("João", "987.654.321-00"));

        System.out.println();
        Fila<Chamado> filaChamados = new Fila<>();
        testarFila("=== Fila de Chamados ===", filaChamados,
                new Chamado(101, "Erro no login"),
                new Chamado(102, "Falha no pagamento"));

        System.out.println();
        Fila<Pedido> filaPedidos = new Fila<>();
        testarFila("=== Fila de Pedidos ===", filaPedidos,
                new Pedido(201, 150.75),
                new Pedido(202, 345.40));
    }

    private static <T> void testarFila(String titulo, Fila<T> fila, T primeiro, T segundo) {
        System.out.println(titulo);
        fila.adicionar(primeiro);
        fila.adicionar(segundo);
        imprimirFila(fila);
        System.out.println("Primeiro elemento: " + fila.primeiro());
        System.out.println("Removendo próximo elemento: " + fila.proximo());
        imprimirFila(fila);
        System.out.println("Quantidade de elementos: " + fila.quantidade());
    }

    private static <T> void imprimirFila(Fila<T> fila) {
        System.out.println("Listando elementos da fila:");
        fila.listar();
    }
}
