package questão01;
public class ThreadCreationDemo {

// O resto do seu código deve vir depois desta linha
    public static void main(String[] args) {
        System.out.println("--- Abordagem 1: Implementando Runnable ---");
        // 1. Criação e Iniciação usando a interface Runnable
        RacerRunnable racer1 = new RacerRunnable(1); // O compilador encontra a classe no arquivo RacerRunnable.java
        Thread thread1 = new Thread(racer1);         
        thread1.start();                             

        System.out.println("\n--- Abordagem 2: Estendendo a Classe Thread ---");
        // 2. Criação e Iniciação estendendo a Classe Thread
        RacerThread thread2 = new RacerThread(2);    // O compilador encontra a classe no arquivo RacerThread.java
        thread2.start();                             

        // Nota: Para que este exemplo rode "limpo" e não fique infinitamente no while(true),
        // uma boa prática seria forçar a interrupção das threads após um tempo.
        try {
            System.out.println("\nThreads principais iniciadas. Aguardando 1 segundo para demonstrar e parar.");
            Thread.sleep(1000); // Pausa a thread principal por 1 segundo
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        // Interrompe as threads para encerrar o programa
        thread1.interrupt();
        thread2.interrupt();
        System.out.println("Threads interrompidas. Demonstração concluída.");
    }
}

// ** REMOVA O CÓDIGO A PARTIR DESTE PONTO: **
// class RacerRunnable implements Runnable { ... }
// class RacerThread extends Thread { ... }