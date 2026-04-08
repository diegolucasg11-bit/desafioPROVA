public class Main {
    public static void main(String[] args) {

        CLIENTE cliente = new CLIENTE("Memphis Depay", 10);

        PEDIDO p1 = new PEDIDO("Pizza Media", 40.0, 2);
        PEDIDO p2 = new PEDIDO("Suco", 6.0, 2);
        PEDIDO p3 = new PEDIDO("Sobremesa", 17.0, 1);

        ContaRestaurante conta = new ContaRestaurante(cliente, p1, p2, p3);

        conta.exibirConta();
    }

}
