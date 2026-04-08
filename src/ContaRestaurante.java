public class ContaRestaurante {
    private CLIENTE cliente;
    private PEDIDO pedido1;
    private PEDIDO pedido2;
    private PEDIDO pedido3;

    public ContaRestaurante(CLIENTE cliente, PEDIDO p1, PEDIDO p2, PEDIDO p3) {
        this.cliente = cliente;
        this.pedido1 = p1;
        this.pedido2 = p2;
        this.pedido3 = p3;
    }

    public double calcularSubtotal() {
        return pedido1.calcularTotalItem()
                + pedido2.calcularTotalItem()
                + pedido3.calcularTotalItem();
    }

    public double calcularTaxaServico() {
        double subtotal = calcularSubtotal();
        if (subtotal > 100) {
            return subtotal * 0.10;
        } else {
            return subtotal * 0.05;
        }
    }

    public double calcularDesconto() {
        String primeiroNome = cliente.getPrimeiroNme().toUpperCase();

        if (primeiroNome.charAt(0) == 'A') {
            return 15.0;
        } else {
            return 0.0;
        }
    }

    public double calculadoraValorFinal() {
        return calcularSubtotal() + calcularTaxaServico() + calcularDesconto();

    }

    public void exibirConta() {
        System.out.println("======= CONTA DO RESTAURANTE =======\n");

        System.out.println("Cliente: " + cliente.nomeMaiusculo());
        System.out.println("Primeiro Nome: " + cliente.getPrimeiroNme());
        System.out.println("Mesa: " + cliente.getMesa());

        System.out.println("\nPedidos:");

        PEDIDO[] PEDIDOS = {pedido1, pedido2, pedido3};

        for (int i = 0; i < PEDIDOS.length; i++) {
            PEDIDO p = PEDIDOS[i];
            System.out.printf("%d - %s | Qtd: %d | Total: R$ %.2f\n",
                    i + 1,
                    p.getDescricao(),
                    p.getQuantidade(),
                    p.calcularTotalItem());
        }

        System.out.printf("\nSubtotal: R$ %.2f\n", calcularSubtotal());
        System.out.printf("Taxa de serviço: R$ %.2f\n", calcularTaxaServico());
        System.out.printf("Desconto: R$ %.2f\n", calcularDesconto());
        System.out.printf("Valor final: R$ %.2f\n", calculadoraValorFinal());
    }
}