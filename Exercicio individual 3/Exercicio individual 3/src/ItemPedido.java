package atividadeCalculoFrete;

public class ItemPedido {

    private String nomeProduto;
    private Integer quantidade;
    private Double precoUnitario;

    public ItemPedido(String nomeProduto, Integer quantidade, Double precoUnitario) {
        this.nomeProduto = nomeProduto;
        this.quantidade = quantidade;
        this.precoUnitario = precoUnitario;
    }

    public String getNomeProduto() {
        return nomeProduto;
    }

    public Integer getQuantidade() {
        return quantidade;
    }

    public Double getPrecoUnitario() {
        return precoUnitario;
    }

    public Double calcularSubtotal() {
        return quantidade * precoUnitario;
    }
}