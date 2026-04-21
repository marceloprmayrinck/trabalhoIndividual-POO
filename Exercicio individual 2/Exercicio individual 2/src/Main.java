import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        int numSaques = 0;
        int limSaques = 3;
        double saqueLimite = 1000.00;
        int opcoes;
        double valorSaldo = 0;

        System.out.println("=== Abertura de Conta ===");
        System.out.print("Numero da conta: ");
        int numero = leitor.nextInt();
        System.out.print("Nome do titular: ");
        String titular = leitor.nextLine();

        contaBanco conta = new contaBanco(int num, String titular);

        do {
            System.out.println("1 - Depositar");
            System.out.println("2 - Sacar");
            System.out.println("3 - Ver Saldo");
            System.out.println("4 - Sair");
            opcoes = leitor.nextInt();


            switch (opcoes) {

                case 1:
                    System.out.println("Qual valor deseja depositar: ");
                    double valorDepositado = leitor.nextDouble();

                    if (valorDepositado <= 0) {
                        System.out.println("Este valor é invalido. Informe um valor valido: ");
                    } else {
                        valorSaldo = valorSaldo + valorDepositado;
                        System.out.printf("Seu novo saldo: R$ %.2f%n", valorSaldo);
                    }
                    break;

                case 2:
                    if (numSaques >= limSaques) {
                        System.out.println("Voce atingiu o limite de saques.");
                    } else {
                        System.out.println("Informe o valor que deseja sacar: R$ ");
                        double valorSaque = leitor.nextDouble();

                        if (valorSaque <= 0) {
                            System.out.println("Valor invalido. Informe um novo valor.");
                        } else if (valorSaque > saqueLimite) {
                            System.out.println("Valor acima do limite para saque.");
                        } else if (valorSaque > valorSaldo) {
                            System.out.println("Valor de saque acima do suficiente do seu saldo.");
                        } else {
                            valorSaldo = valorSaldo - valorSaque;
                            numSaques++;
                            System.out.printf("Seu novo saldo: R$ %.2f%n", valorSaldo);
                        }
                    }
                    break;

                case 3:
                    System.out.printf("Saldo atual: R$ %.2f%n", valorSaldo);
                    break;

                case 4:
                    System.out.println("Ate logo! ");
                    break;
            }

        } while (opcoes != 4);

        leitor.close();
    }
}