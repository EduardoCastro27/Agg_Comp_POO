package objetiva3;

import java.util.ArrayList;

public class Pedido {
    class ItemPedido {
        String nome;
        double preco;
        int quantidade;

        public ItemPedido(String nome, double preco, int quantidade) {
            this.nome = nome;
            this.preco = preco;
            this.quantidade = quantidade;
        }

        double subtotal() {
            return preco * quantidade;
        }
    }
    ArrayList<ItemPedido> itens = new ArrayList<>();
    void adicionarItem(String nome, double preco, int quantidade) {
        ItemPedido item = new ItemPedido(nome, preco, quantidade);
        itens.add(item);
    }

    double valorTotal() {
        double total = 0;
        for (ItemPedido item : itens) {
            total += item.subtotal();
        }
        return total;
    }
}
