public abstract sealed class Veiculos implements Fretavel, Tributavel
        permits Caminhao, carroPasseio {

    private final String placa;
    private final String marca;
    private double valorLocacao;
    private final int anoFabricacao;
    private double precoFipe;

    public Veiculo(String placa, String marca, double valorLocacao, int anoFabricacao, double precoFipe) {

        if (placa == null || placa.isBlank())
            throw new IllegalArgumentException("Placa não pode ser nula ou vazia.");
        if (marca == null || marca.isBlank())
            throw new IllegalArgumentException("Marca não pode ser nula ou vazia.");
        if (valorLocacao <= 0)
            throw new IllegalArgumentException(
                    "Valor de locação diária deve ser maior que zero. Recebido: " + valorLocacao);

        int anoAtual = java.time.Year.now().getValue();
        if (anoFabricacao < 1886 || anoFabricacao > anoAtual)
            throw new IllegalArgumentException(
                    "Ano de fabricação inválido. Deve estar entre 1886 e " + anoAtual
                            + ". Recebido: " + anoFabricacao);

        if (precoFipe <= 0)
            throw new IllegalArgumentException(
                    "Preço FIPE deve ser maior que zero. Recebido: " + precoFipe);

        this.placa              = placa.toUpperCase().trim();
        this.marca              = marca.trim();
        this.valorLocacao = valorLocacao;
        this.anoFabricacao      = anoFabricacao;
        this.precoFipe          = precoFipe;
    }

    protected boolean isIsentoIpva() {
        int anoAtual = java.time.Year.now().getValue();
        return (anoAtual - anoFabricacao) > 20;
    }

    public String getPlaca()              { return placa; }
    public String getMarca()              { return marca; }
    public double getValorLocacaoDiaria() { return valorLocacao; }
    public int    getAnoFabricacao()      { return anoFabricacao; }
    public double getPrecoFipe()          { return precoFipe; }

    public void setValorLocacao(double valorLocacaoDiaria) {
        if (valorLocacao <= 0)
            throw new IllegalArgumentException(
                    "Valor de locação diária deve ser maior que zero. Recebido: " + valorLocacao);
        this.valorLocacao = valorLocacao;
    }

    public void setPrecoFipe(double precoFipe) {
        if (precoFipe <= 0)
            throw new IllegalArgumentException(
                    "Preço FIPE deve ser maior que zero. Recebido: " + precoFipe);
        this.precoFipe = precoFipe;
    }

    @Override
    public String toString() {
        return String.format(
                "%s [placa=%s, marca=%s, ano=%d, diária=R$%.2f, FIPE=R$%.2f]",
                getClass().getSimpleName(), placa, marca,
                anoFabricacao, valorLocacao, precoFipe);
    }
}