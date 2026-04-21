public final class carroPasseio extends Veiculos {

    public carroPasseio(String placa, String marca, double valorLocacaoDiaria,
                        int anoFabricacao, double precoFipe) {
        super(placa, marca, valorLocacaoDiaria, anoFabricacao, precoFipe);
    }

    @Override
    public double alugarVeiculo(double pesoCarga, int dias) {
        if (pesoCarga < 0)
            throw new IllegalArgumentException(
                    "Peso da carga não pode ser negativo. Recebido: " + pesoCarga);
        if (dias <= 0)
            throw new IllegalArgumentException(
                    "Número de dias deve ser maior que zero. Recebido: " + dias);

        return getValorLocacaoDiaria() * dias;
    }

    @Override
    public double calcularIpva() {
        if (isIsentoIpva()) return 0.0;
        return getPrecoFipe() * 0.04;
    }
}