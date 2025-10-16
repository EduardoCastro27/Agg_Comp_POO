package objetiva3;

public class Execute {
    public static void main(String[] args) {
        Pedido pedido = new Pedido();
        pedido.adicionarItem("Mause", 80.0, 1);
        pedido.adicionarItem("Teclado", 150.0, 2);

        System.out.println("O pedido deu: R$ " + pedido.valorTotal());
    }
}
