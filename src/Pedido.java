import java.util.ArrayList;

public class Pedido {
    class ItemPedido {
        String nomeProduto;
        int quantidade;
        double precoUnitario;

        ItemPedido(String nomeProduto, int quantidade, double precoUnitario) {
            this.nomeProduto = nomeProduto;
            this.quantidade = quantidade;
            this.precoUnitario = precoUnitario;
        }

        double subtotal() {
            return quantidade * precoUnitario;
        }
    }

    ArrayList<ItemPedido> itens = new ArrayList<>();

    void adicionarItem(String nome, int qtd, double preco) {
        itens.add(new ItemPedido(nome, qtd, preco));
    }
    double valorTotal() {
        double total = 0;
        for (ItemPedido item : itens) {
            total += item.subtotal();
        }
        return total;
    }
}