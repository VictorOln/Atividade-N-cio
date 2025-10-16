// Arquivo: Simulador.java
public class Simulador {
    public static void main(String[] args) {
        // 1. Cria o recurso compartilhado (Depósito)
        Deposito deposito = new Deposito();

        // 2. Cria as instâncias de Produtor e Consumidor
        // Produtor: produz a cada 200 ms (mais lento que o consumidor)
        Produtor produtor = new Produtor(deposito, 200);

        // Consumidor: consome a cada 100 ms (mais rápido que o produtor)
        Consumidor consumidor = new Consumidor(deposito, 100);

        System.out.println("--- INICIANDO SIMULAÇÃO PRODUTOR/CONSUMIDOR ---");
        System.out.println("Produtor deve produzir 100 caixas. Consumidor deve consumir 20 caixas.");
        System.out.println("----------------------------------------------\n");

        // 3. Inicia as threads para processamento simultâneo
        produtor.start();
        consumidor.start();

        // Opcional: Esperar as threads terminarem para verificar o estado final
        try {
            produtor.join();
            consumidor.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("\n----------------------------------------------");
        System.out.println("SIMULAÇÃO CONCLUÍDA.");
        System.out.println("Estado final do Depósito: " + deposito.getItens() + " caixas.");
        System.out.println("----------------------------------------------");
    }
}