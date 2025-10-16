// Arquivo: Produtor.java

import questao03.Deposito;

public class Produtor extends Thread {
    private final Deposito deposito;
    private final int tempoEntreProducoes; // Milissegundos
    private int totalProduzido = 0;
    private final int LIMITE_PRODUCAO = 100;

    public Produtor(Deposito deposito, int tempoEntreProducoes) {
        this.deposito = deposito;
        this.tempoEntreProducoes = tempoEntreProducoes;
    }

    @Override
    public void run() {
        // Produção não deve ser contínua e se encerra após 100 caixas
        while (totalProduzido < LIMITE_PRODUCAO) {
            int caixasParaProduzir = Math.min(10, LIMITE_PRODUCAO - totalProduzido); // Produz no máximo 10 caixas por vez

            try {
                // 1. Invoca o método colocar
                deposito.colocar(caixasParaProduzir);
                totalProduzido += caixasParaProduzir;

                // 2. Aguarda o tempo entre produções
                Thread.sleep(tempoEntreProducoes);

            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.out.println("Produtor interrompido.");
                return;
            }
        }
        System.out.println("\n*** Produtor encerrou. Total produzido: " + totalProduzido + " ***\n");
    }
}