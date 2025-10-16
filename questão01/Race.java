
package questão01;
import java.util.ArrayList;
import java.util.List;

public class Race {

    public static void main(String[] args) {
        System.out.println("--- INÍCIO DA CORRIDA: Fase 1 (ÍMPARES) ---");

        List<Thread> impares = new ArrayList<>();
        List<Thread> pares = new ArrayList<>();

        // 1. Criação e Separação dos Racers
        for (int i = 1; i <= 10; i++) {
            RacerRunnable racerTask = new RacerRunnable(i);
            Thread racerThread = new Thread(racerTask);
            
            // Define prioridades para balancear (opcional, mas boa prática)
            racerThread.setPriority(Thread.NORM_PRIORITY); 

            if (i % 2 != 0) {
                impares.add(racerThread); // Ímpares: 1, 3, 5, 7, 9
            } else {
                pares.add(racerThread);   // Pares: 2, 4, 6, 8, 10
            }
        }

        // 2. Inicia a Corrida dos Ímpares (Fase 1)
        for (Thread t : impares) {
            t.start();
        }

        // 3. Thread Principal Espera pelos Ímpares (Usando join)
        System.out.println("\n[MAIN THREAD] Aguardando o término de todas as Threads ímpares (JOIN).");
        try {
            for (Thread t : impares) {
                t.join(); // Faz a Thread principal esperar até que 't' termine.
                // Isso garante que todos os ímpares terminem antes de prosseguir.
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println("\n--- INÍCIO DA CORRIDA: Fase 2 (PARES) ---");

        // 4. Inicia a Corrida dos Pares (Fase 2)
        for (Thread t : pares) {
            t.start();
        }

        // 5. Opcional: Esperar que os Pares também terminem para encerrar o programa
        try {
            for (Thread t : pares) {
                t.join();
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        System.out.println("\n*** PROGRAMA PRINCIPAL FINALIZADO: Todas as 10 Threads concluíram. ***");
    }
}