public class Deposito {
    private int itens = 0;
    private final int CAPACIDADE_MAXIMA = 50;

    // Método Sincronizado para Colocar (Produtor) - Mantém a espera com wait()
    public synchronized void colocar(int quantidade) throws InterruptedException {
        // Validação da Capacidade Máxima: se for tentar ultrapassar, o produtor espera
        while (itens + quantidade > CAPACIDADE_MAXIMA) {
            System.out.println("  [DEPÓSITO] Cheio! Produtor esperando. Itens: " + itens);
            wait();
        }

        itens += quantidade;
        System.out.println("  [DEPÓSITO] Produziu: " + quantidade + ". Total Itens: " + itens);

        // Notifica quem estiver esperando (Consumidor)
        notifyAll();
    }

    // Método Sincronizado para Retirar (Consumidor)
    public synchronized void retirar(int quantidade) throws InterruptedException {
        // 1. REGRA 1: Validação da Quantidade (Valor > 0)
        if (quantidade <= 0) {
            System.out.println("  [DEPÓSITO] ERRO: Tentativa de retirar quantidade não positiva (" + quantidade + "). Ação ignorada.");
            return;
        }

        // 2. REGRA 2: Abordagem de Erro (para permitir a re-tentativa na classe Consumidor)
        // Se não houver itens suficientes, LANÇA UMA EXCEÇÃO em vez de fazer a thread esperar (wait).
        if (itens < quantidade) {
            // Em Java, RuntimeException (como IllegalStateException) não precisa ser declarada no throws
            throw new IllegalStateException("Itens insuficientes para retirada. Necessário: " + quantidade + ", Disponível: " + itens);
        }

        // Se chegou aqui, a retirada é válida e há itens:
        itens -= quantidade;
        System.out.println("  [DEPÓSITO] Consumiu: " + quantidade + ". Total Itens: " + itens);

        // Notifica quem estiver esperando (Produtor)
        notifyAll();
    }

    public int getItens() {
        return itens;
    }
}