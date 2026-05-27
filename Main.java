import java.time.LocalDateTime;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        // Criar um cliente
        Cliente cliente = new Cliente(1, "Ana Paula", "ana@email.com", "11999998888");

        // Criar produtos
        Comida comida = new Comida(1, "Tostex", 10.0, true);
        Bebida bebida = new Bebida(2, "Café com leite", 6.0, "grande");

        // Criar itens de pedido
        ItemPedido item1 = new ItemPedido(comida, 2); // 2 tostex
        ItemPedido item2 = new ItemPedido(bebida, 1); // 1 café

        // Criar pedido
        Pedido pedido = new Pedido(1001, cliente, LocalDateTime.now(), new ArrayList<>());

        // Adicionar itens
        pedido.adicionarItem(item1);
        pedido.adicionarItem(item2);

        // Exibir detalhes
        System.out.println("=== RESUMO DO PEDIDO ===");
        System.out.println("Cliente: " + cliente.getNome());
        for (ItemPedido item : pedido.getItens()) {
            Produto produto = item.getProduto();
            System.out.printf("%s x%d - R$ %.2f cada (Total: R$ %.2f)%n",
                    produto.getNome(),
                    item.getQuantidade(),
                    produto.calcularPrecoFinal(),
                    item.getSubtotal());
        }

        System.out.printf("TOTAL DO PEDIDO: R$ %.2f%n", pedido.calcularTotal());
    }
}
