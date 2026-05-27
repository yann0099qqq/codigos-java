import java.time.LocalDateTime;
import java.util.List;
import java.util.ArrayList;

public class Pedido {
    private int id;
    private Cliente cliente;
    private LocalDateTime dataHora;
    private List<ItemPedido> itens;

    public Pedido(int id, Cliente cliente, LocalDateTime dataHora, List<ItemPedido> itens) {
        this.id = id;
        this.cliente = cliente;
        this.dataHora = dataHora;
        this.itens = itens;
    }

    public int getId() {
        return id;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public List<ItemPedido> getItens() {
        return itens;
    }

    public void adicionarItem(ItemPedido item) {
        itens.add(item);
    }

    public double calcularTotal() {
        double total = 0.0;
        for (ItemPedido item : itens) {
            total += item.getSubtotal();
        }
        return total;
    }
}
