public class contaBancaria {

    private int num;
    private String titular;
    private double saldo;
    private int numSaques;

    private static final int limSaques = 3;
    private static final double saqueLimite = 1000.00;
    private static final double bonus = 50.00;


    public void contaBanco(int num, String titular) {
        this.num = num;
        this.titular = titular;
        this.saldo = bonus;
        this.numSaques = 0;
        System.out.printf("Conta criada com sucesso! Bonus de boas-vindas: R$ %.2f%n", bonus);
    }

    public void depositar(double valor) {
        if (valor <= 0) {
            System.out.println("Valor invalido. Informe um valor valido.");
        } else {
            this.saldo += valor;
            System.out.printf("Deposito realizado! Novo saldo: R$ %.2f%n", this.saldo);
        }
    }

    public void sacar(double valor) {
        if (numSaques >= limSaques) {
            System.out.println("Voce atingiu o limite de saques.");
        } else if (valor <= 0) {
            System.out.println("Valor invalido. Informe um novo valor.");
        } else if (valor > saqueLimite) {
            System.out.println("Valor acima do limite por saque (R$ 1000,00).");
        } else if (valor > this.saldo) {
            System.out.println("Saldo insuficiente para realizar o saque.");
        } else {
            this.saldo -= valor;
            this.numSaques++;
            System.out.printf("Saque realizado! Novo saldo: R$ %.2f%n", this.saldo);
        }
    }

    public void exibirSaldo() {
        System.out.printf("Saldo atual: R$ %.2f%n", this.saldo);
    }

    public int getNumero() { return num; }
    public String getTitular() { return titular; }
    public double getSaldo() { return saldo; }

}
