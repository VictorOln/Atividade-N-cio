package questão01;
// O resto do seu código deve vir depois desta linha
class RacerThread extends Thread {
    private final int racerId;

    public RacerThread(int racerId) {
        this.racerId = racerId;
    }

    @Override
    public void run() {
        while (true) {
            System.out.println("Racer " + racerId + " - imprimindo (Thread Class)");

            try {
                Thread.sleep(50);
            } catch (InterruptedException e) {
                System.out.println("Racer " + racerId + " (Thread Class) interrompido durante sleep.");
                interrupt();
                break;
            }

            if (isInterrupted()) {
                System.out.println("Racer " + racerId + " (Thread Class) interrompido.");
                break;
            }
        }
    }
}