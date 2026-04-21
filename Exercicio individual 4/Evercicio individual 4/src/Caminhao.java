public final class Caminhao extends Veiculos {


    private final double capacidadeCarga;

    public Caminhao(String placa, String marca, double valorLocacaoDiaria, int anoFabricacao, double precoFipe,
                    double capacidadeCarga) {

        super(placa, marca, valorLocacaoDiaria, anoFabricacao, precoFipe);

        if (capacidadeCarga <= 0)
            throw new IllegalArgumentException(
                    "Capacidade de carga deve ser maior que zero. Recebido: "
                            + capacidadeCarga);

        this.capacidadeCarga = capacidadeCarga;
    }

    @Override
    public double alugarVeiculo(double pesoCarga, int dias) {
        if (pesoCarga < 0)
            throw new IllegalArgumentException(
                    "Peso da carga não pode ser negativo. Recebido: " + pesoCarga);
        if (dias <= 0)
            throw new IllegalArgumentException(
                    "Número de dias deve ser maior que zero. Recebido: " + dias);

        double valorTotal = getValorLocacaoDiaria() * dias;

        if (pesoCarga > capacidadeCarga) {
            System.out.printf("  ⚠ Sobrecarga detectada (%.2f t > %.2f t): acréscimo de 10%% aplicado.%n",
                    pesoCarga, capacidadeCarga);
            valorTotal *= 1.10;
        }

        return valorTotal;
    }

    @Override
    public double calcularIpva() {
        if (isIsentoIpva()) return 0.0;
        return getPrecoFipe() * 0.015;
    }

    public double getCapacidadeCarga() { return capacidadeCarga; }

    @Override
    public String toString() {
        return super.toString() + String.format(", capacidade=%.2f t", capacidadeCarga);
    }
}