package teste.runneable;

public class ExemploThread3 {

    public static void main(String[] args) {

        TesteRunnable r = new TesteRunnable();

        Thread testar = new Thread(r, "Thread-0");
        Thread avaliar = new Thread(r, "Thread-1");
        Thread examinar = new Thread(r, "Thread-2");

        Thread s = new Thread(r, "Thread-3"); // opcional

        // Inicia as threads
        testar.start();
        avaliar.start();
        examinar.start();
        s.start();
    }
}

