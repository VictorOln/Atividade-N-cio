// Arquivo: Consumidor.java
public class Consumidor extends Thread {
    private final Deposito deposito;
    private final int tempoEntreConsumos; // Milissegundos
    private int totalConsumido = 0;
    private final int LIMITE_CONSUMO = 20;

    public Consumidor(Deposito deposito, int tempoEntreConsumos) {
        this.deposito = deposito;
        this.tempoEntreConsumos = tempoEntreConsumos;
    }

    @Override
    public void run() {
        // Consumo se encerra após 20 caixas
        while (totalConsumido < LIMITE_CONSUMO) {
            int caixasParaConsumir = Math.min(5, LIMITE_CONSUMO - totalConsumido); // Consome no máximo 5 caixas por vez

            try {
                // 1. Invoca o método retirar
                deposito.retirar(caixasParaConsumir);
                totalConsumido += caixasParaConsumir;

                // 2. Aguarda o tempo entre consumos
                Thread.sleep(tempoEntreConsumos);

            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.out.println("Consumidor interrompido.");
                return;
            }
        }
        System.out.println("\n*** Consumidor encerrou. Total consumido: " + totalConsumido + " ***\n");
    }
}