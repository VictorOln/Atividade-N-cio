public class Deposito {
    private int itens = 0;
    private final int CAPACIDADE_MAXIMA = 50;

    // ... O método 'colocar' permanece o mesmo
    public synchronized void colocar(int quantidade) throws InterruptedException {
        // Enquanto o depósito estiver cheio (ou perto de estourar a capacidade)
        while (itens + quantidade > CAPACIDADE_MAXIMA) {
            System.out.println("  [DEPÓSITO] Cheio! Produtor esperando. Itens: " + itens);
            wait();
        }

        itens += quantidade;
        System.out.println("  [DEPÓSITO] Produziu: " + quantidade + ". Total Itens: " + itens);

        // Notifica todos que estão esperando (provavelmente o consumidor) que itens foram adicionados
        notifyAll();
    }

    // Método Sincronizado para Retirar (Consumir)
    public synchronized void retirar(int quantidade) throws InterruptedException {
        // *** NOVA VALIDAÇÃO SOLICITADA: Retirar itens somente se o valor deles for maior que 0 ***
        if (quantidade <= 0) {
            System.out.println("  [DEPÓSITO] ERRO: Tentativa de retirar quantidade não positiva (" + quantidade + "). Ação ignorada.");
            return; // Encerra o método se a quantidade for inválida
        }

        // Condição original: Enquanto não houver itens suficientes para a retirada
        while (itens < quantidade) {
            System.out.println("  [DEPÓSITO] Vazio! Consumidor esperando. Itens: " + itens);
            wait();
        }

        itens -= quantidade;
        System.out.println("  [DEPÓSITO] Consumiu: " + quantidade + ". Total Itens: " + itens);

        // Notifica todos que estão esperando (provavelmente o produtor) que itens foram retirados
        notifyAll();
    }

    public int getItens() {
        return itens;
    }
}