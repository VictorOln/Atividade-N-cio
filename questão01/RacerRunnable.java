
package questão01;
// O resto do seu código deve vir depois desta linha
class RacerRunnable implements Runnable {
    private final int racerId;
    private static final int MAX_IMPRESSIONS = 1000; // Constante para o limite
// O resto do seu código deve vir depois desta linha
    public RacerRunnable(int racerId) {
        this.racerId = racerId;
    }

    @Override
    public void run() {
        // Altera o while(true) para um loop de 1000 iterações
        for (int i = 0; i < MAX_IMPRESSIONS; i++) {
            System.out.println("Racer " + racerId + " - imprimindo (" + (i + 1) + "/" + MAX_IMPRESSIONS + ")");

            try {
                // Mantemos o sleep para simular trabalho e permitir trocas de contexto
                Thread.sleep(1); 
            } catch (InterruptedException e) {
                // Se for interrompida, saímos
                Thread.currentThread().interrupt();
                break;
            }
            
            // Também verificamos a interrupção caso a Thread principal queira parar
            if (Thread.currentThread().isInterrupted()) {
                break;
            }
        }
        System.out.println(">>> Racer " + racerId + " FINALIZOU as 1000 impressões. <<<");
    }
}