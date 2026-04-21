package atividadeCalculoFrete;

public class Pedido {

    private Cliente cliente;
    private ItemPedido[] itens;
    private Double valorFrete;

    public Pedido(Cliente cliente) {
        this.cliente = cliente;
        this.itens = new ItemPedido[10];
    }

    public void adicionarItem(ItemPedido item) {
        for (Integer i = 0; i < itens.length; i++) {
            if (itens[i] == null) {
                itens[i] = item;
                return;
            }
        }
        System.out.println("A lista de itens está cheia.");
    }

    private Double calcularTotalItens() {
        Double total = 0.0;
        for (Integer i = 0; i < itens.length; i++) {
            if (itens[i] != null) {
                total += itens[i].calcularSubtotal();
            }
        }
        return total;
    }

    public void fecharPedido() {
        Double valorTotalItens = calcularTotalItens();

        if (valorTotalItens > 250.0) {
            this.valorFrete = 0.0;
        } else {
            this.valorFrete = 25.0;
        }

        imprimirRecibo(valorTotalItens);
    }

    private void imprimirRecibo(Double valorTotalItens) {
        System.out.println("========= IMPRESSÃO RECIBO =========\n");
        System.out.println("Cliente: " + cliente.getNome());
        System.out.println("\nItens do Pedido:");

        for (Integer i = 0; i < itens.length; i++) {
            if (itens[i] != null) {
                System.out.printf("- %s (Qtd: %d) \n -> Subtotal: R$ %.2f\n",
                        itens[i].getNomeProduto(), itens[i].getQuantidade(), itens[i].calcularSubtotal());
            }
        }

        System.out.println("\n====================================");
        System.out.printf("Total dos Itens: R$ %.2f\n", valorTotalItens);
        System.out.printf("Valor do Frete:  R$ %.2f\n", valorFrete);
        System.out.printf("TOTAL A PAGAR:   R$ %.2f\n", (valorTotalItens + valorFrete));
        System.out.println("====================================\n");
    }
}
