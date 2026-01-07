package teste.runneable;

public class TesteRunnable implements Runnable {
    @Override
    public void run() {
        // Exibe o nome da thread que está executando
        System.out.println("Executando " + Thread.currentThread().getName());
    }
}