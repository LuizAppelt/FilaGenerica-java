public class Main {
    public static void main(String[] args) {
        
        System.out.println("=== TESTE: FILA DE CLIENTES ===");
        Fila<Cliente> filaClientes = new Fila<>();
        filaClientes.adicionar(new Cliente("João Silva", "111.111.111-11"));
        filaClientes.adicionar(new Cliente("Maria Souza", "222.222.222-22"));
        
        System.out.println("\nListando elementos:");
        filaClientes.listar();
        
        System.out.println("\nPrimeiro elemento da fila: " + filaClientes.primeiro());
        System.out.println("Removendo próximo elemento: " + filaClientes.proximo());
        
        System.out.println("\nListando elementos restantes:");
        filaClientes.listar();
        System.out.println("Quantidade armazenada: " + filaClientes.quantidade());
        
        System.out.println("\n------------------------------------------------\n");

        System.out.println("=== TESTE: FILA DE CHAMADOS ===");
        Fila<Chamado> filaChamados = new Fila<>();
        filaChamados.adicionar(new Chamado(101, "Computador não liga"));
        filaChamados.adicionar(new Chamado(102, "Impressora sem tinta"));
        
        System.out.println("\nListando elementos:");
        filaChamados.listar();
        
        System.out.println("\nPrimeiro elemento da fila: " + filaChamados.primeiro());
        System.out.println("Removendo próximo elemento: " + filaChamados.proximo());
        
        System.out.println("\nListando elementos restantes:");
        filaChamados.listar();
        System.out.println("Quantidade armazenada: " + filaChamados.quantidade());

        System.out.println("\n------------------------------------------------\n");

        System.out.println("=== TESTE: FILA DE PEDIDOS ===");
        Fila<Pedido> filaPedidos = new Fila<>();
        filaPedidos.adicionar(new Pedido(5001, 150.50));
        filaPedidos.adicionar(new Pedido(5002, 340.90));
        
        System.out.println("\nListando elementos:");
        filaPedidos.listar();
        
        System.out.println("\nPrimeiro elemento da fila: " + filaPedidos.primeiro());
        System.out.println("Removendo próximo elemento: " + filaPedidos.proximo());
        
        System.out.println("\nListando elementos restantes:");
        filaPedidos.listar();
        System.out.println("Quantidade armazenada: " + filaPedidos.quantidade());
    }
}