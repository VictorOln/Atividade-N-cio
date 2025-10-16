// Arquivo: Consumidor.java
public class Consumidor extends Thread {
    private final Deposito deposito;
    private final int tempoEntreConsumos; // Tempo de pausa entre tentativas
    private int totalConsumido = 0;
    private final int LIMITE_CONSUMO = 20;
    private final int VALOR_RETRADA = 1; // Simplificando para retirar 1 caixa por vez

    public Consumidor(Deposito deposito, int tempoEntreConsumos) {
        this.deposito = deposito;
        this.tempoEntreConsumos = tempoEntreConsumos;
    }

    @Override
    public void run() {
        // Consumo se encerra após 20 caixas
        while (totalConsumido < LIMITE_CONSUMO) {
            
            try {
                // Tenta retirar uma caixa por vez
                deposito.retirar(VALOR_RETRADA);
                totalConsumido += VALOR_RETRADA;
                
                // Se a retirada foi bem-sucedida, aguarda o tempo de pausa normal
                Thread.sleep(tempoEntreConsumos);

            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.out.println("Consumidor interrompido.");
                return;
            } catch (IllegalStateException e) {
                // Captura a exceção se o Deposito.retirar() for modificado para lançar uma exceção 
                // em vez de usar wait(). Como a nossa implementação original usa wait(), vamos focar no sleep:
                
                // --- IMPLEMENTAÇÃO DA NOVA REGRA: Esperar 200 ms e tentar novamente ---
                try {
                    System.out.println("  [CONSUMIDOR] Depósito vazio. Esperando 200ms para re-tentar...");
                    Thread.sleep(200); // Espera 200 ms e tenta novamente no próximo loop
                } catch (InterruptedException ie) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }
        }
        System.out.println("\n*** Consumidor encerrou. Total consumido: " + totalConsumido + " ***\n");
    }
}