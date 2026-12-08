
import java.util.Random;

public class Assistent extends Thread {

    private Esdeveniment esdeveniment;
    private Random rnd;

    public Assistent(String nom, Esdeveniment esdeveniment) {
        super(nom);
        this.esdeveniment = esdeveniment;
        this.rnd = new Random();
    }

    @Override
    public void run() {
        try {
            while (true) {
                if (rnd.nextDouble() < 0.7) {
                    esdeveniment.ferReserva(this);
                } else {
                    esdeveniment.cancelaReserva(this);
                }
                Thread.sleep(rnd.nextInt(1001));
            }
        } catch (InterruptedException e) {
            System.err.println(getName() + " interrumpido");
            interrupt();
        }
    }
}
