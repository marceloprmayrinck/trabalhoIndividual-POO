public class Main {
    public static void main(String[] args) {


        Caminhao caminhao = null;
        try {
            caminhao = new Caminhao("ABC1D23", "Scania", 2000.00, 2018, 280000.00, 15.0);
            System.out.println("Caminhão criado: " + caminhao);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro ao criar caminhão: " + e.getMessage());
        }


        carroPasseio carro = null;
        try {
            carro = new carroPasseio("DFS5P78", "Toyota", 300.00, 2015, 90000.00);
            System.out.println("Carro criado:    " + carro);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro ao criar carro: " + e.getMessage());
        }


        carroPasseio carroAntigo = null;
        try {
            carroAntigo = new carroPasseio("NDG1253", "Ford", 120.00, 1990, 18000.00);
            System.out.println("Carro antigo criado: " + carroAntigo);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro ao criar carro antigo: " + e.getMessage());
        }


        Caminhao caminhaoAntigo = null;
        try {
            caminhaoAntigo = new Caminhao("VBM1235", "Iveco", 1200.00, 1998, 95000.00, 20.0);
            System.out.println("Caminhão antigo criado: " + caminhaoAntigo);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro ao criar caminhão antigo: " + e.getMessage());
        }




        if (caminhao != null) {
            try {
                double valor = caminhao.alugarVeiculo(10.0, 3);
                System.out.printf("Caminhão | carga=10t (dentro do limite) | 3 dias -> R$%.2f%n", valor);
            } catch (IllegalArgumentException e) {
                System.out.println("Erro na locação: " + e.getMessage());
            }

            try {
                double valor = caminhao.alugarVeiculo(20.0, 3);
                System.out.printf("Caminhão | carga=20t (acima do limite)  | 3 dias -> R$%.2f%n", valor);
            } catch (IllegalArgumentException e) {
                System.out.println("Erro na locação: " + e.getMessage());
            }
        }

        if (carro != null) {
            try {
                double valor = carro.alugarVeiculo(0, 5);
                System.out.printf("CarroPasseio | 5 dias -> R$%.2f%n", valor);
            } catch (IllegalArgumentException e) {
                System.out.println("Erro na locação: " + e.getMessage());
            }
        }


        if (caminhao != null)
            System.out.printf("IPVA Caminhão 2018  (1,5%%  de R$280.000): R$%.2f%n", caminhao.calcularIpva());

        if (carro != null)
            System.out.printf("IPVA CarroPasseio 2015 (4%% de R$75.000):   R$%.2f%n", carro.calcularIpva());

        if (carroAntigo != null)
            System.out.printf("IPVA Carro 1990 (isento):                  R$%.2f%n", carroAntigo.calcularIpva());

        if (caminhaoAntigo != null)
            System.out.printf("IPVA Caminhão 1998 (isento):               R$%.2f%n", caminhaoAntigo.calcularIpva());



        testarCriacaoInvalida("Placa vazia", () ->
                new carroPasseio("", "Honda", 200.00, 2020, 80000.00));


        testarCriacaoInvalida("Marca nula", () ->
                new carroPasseio("DAS4321", null, 200.00, 2012, 60000.00));

        testarCriacaoInvalida("Diária negativa", () ->
                new carroPasseio("FGN2352", "BMW", -50.00, 2024, 100000.00));


        testarCriacaoInvalida("Diária zero", () ->
                new carroPasseio("MIU4124", "BMW", 0, 2015, 120000.00));


        testarCriacaoInvalida("Ano de fabricação futuro (2099)", () ->
                new carroPasseio("DFH5239", "FIAT", 300.00, 2099, 40000.00));


        testarCriacaoInvalida("Ano de fabricação < 1900", () ->
                new carroPasseio("AVH2351", "Renault", 250.00, 1800, 60000.00));


        testarCriacaoInvalida("Preço FIPE zero", () ->
                new Caminhao("BDF4864", "Scania", 2000.00, 2019, 0, 10.0));


        testarCriacaoInvalida("Capacidade de carga negativa", () ->
                new Caminhao("AGG5326", "Mercedes", 3000.00, 2025, 850000.00, -5.0));


        testarCriacaoInvalida("Capacidade de carga zero", () ->
                new Caminhao("MFN6748", "Volvo", 4000.00, 2026, 790000.00, 0));




        final Caminhao caminhaoFinal = caminhao;
        if (caminhaoFinal != null) {

            testarMetodoInvalido("Peso de carga negativo", () ->
                    caminhaoFinal.alugarVeiculo(-1.0, 3));


            testarMetodoInvalido("Número de dias = 0", () ->
                    caminhaoFinal.alugarVeiculo(5.0, 0));


            testarMetodoInvalido("Número de dias negativo", () ->
                    caminhaoFinal.alugarVeiculo(10.0, -2));
        }

        final carroPasseio carroFinal = carro;
        if (carroFinal != null) {
            testarMetodoInvalido("CarroPasseio: peso negativo", () ->
                    carroFinal.alugarVeiculo(-0.5, 2));

            testarMetodoInvalido("CarroPasseio: dias = 0", () ->
                    carroFinal.alugarVeiculo(0, 0));
        }


    }


    private static void testarCriacaoInvalida(String descricao, Runnable operacao) {
        try {
            operacao.run();
            System.out.println("[FALHA - deveria ter lançado exceção] " + descricao);
        } catch (IllegalArgumentException e) {
            System.out.printf("[OK] %-45s -> %s%n", descricao, e.getMessage());
        }
    }


    private static void testarMetodoInvalido(String descricao, Runnable operacao) {
        testarCriacaoInvalida(descricao, operacao);
    }
}

