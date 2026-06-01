public class Main {
    public static void main(String[] args) {
        IO.println("=== Fila de Clientes ===");
        Fila<Cliente> filaClientes = new Fila<>();
        filaClientes.adicionar(new Cliente("Maria", "123.456.789-00"));
        filaClientes.adicionar(new Cliente("João", "987.654.321-00"));
        imprimirFila(filaClientes);
        IO.println("Primeiro cliente: " + filaClientes.primeiro());
        IO.println("Removendo próximo cliente: " + filaClientes.proximo());
        imprimirFila(filaClientes);
        IO.println("Quantidade de clientes: " + filaClientes.quantidade());

        IO.println();
        IO.println("=== Fila de Chamados ===");
        Fila<Chamado> filaChamados = new Fila<>();
        filaChamados.adicionar(new Chamado(101, "Erro no login"));
        filaChamados.adicionar(new Chamado(102, "Falha no pagamento"));
        imprimirFila(filaChamados);
        IO.println("Primeiro chamado: " + filaChamados.primeiro());
        IO.println("Removendo próximo chamado: " + filaChamados.proximo());
        imprimirFila(filaChamados);
        IO.println("Quantidade de chamados: " + filaChamados.quantidade());

        IO.println();
        IO.println("=== Fila de Pedidos ===");
        Fila<Pedido> filaPedidos = new Fila<>();
        filaPedidos.adicionar(new Pedido(201, 150.75));
        filaPedidos.adicionar(new Pedido(202, 345.40));
        imprimirFila(filaPedidos);
        IO.println("Primeiro pedido: " + filaPedidos.primeiro());
        IO.println("Removendo próximo pedido: " + filaPedidos.proximo());
        imprimirFila(filaPedidos);
        IO.println("Quantidade de pedidos: " + filaPedidos.quantidade());
    }

    private static <T> void imprimirFila(Fila<T> fila) {
        IO.println("Listando elementos da fila:");
        fila.listar();
    }
}
