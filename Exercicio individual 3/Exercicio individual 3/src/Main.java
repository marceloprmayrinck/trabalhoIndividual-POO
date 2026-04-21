package atividadeCalculoFrete;

public class Main {
            public static void main(String[] args) {

                Cliente cliente1 = new Cliente("Fulano da Silva");
                Pedido pedido1 = new Pedido(cliente1);
                pedido1.adicionarItem(new ItemPedido("Monitor Gamer", 1, 800.00));

                pedido1.fecharPedido();

                Cliente cliente2 = new Cliente("Ciclano de Souza");
                Pedido pedido2 = new Pedido(cliente2);
                pedido2.adicionarItem(new ItemPedido("Mouse Pad", 1, 50.00));
                pedido2.adicionarItem(new ItemPedido("Teclado Simples", 1, 150.00));

                pedido2.fecharPedido();

            }
        }
    }