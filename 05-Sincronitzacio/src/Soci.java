
import java.util.Random;

public class Soci extends Thread {

    private static final float aportacio = 10f;
    private static final int esperaMax = 100;
    private static final int maxAnys = 10;
    private Compte compte;
    private Random rnd;

    public Soci() {
        this.compte = Compte.getInstance();
        this.rnd = new Random();
    }

    public Compte getCompte() {
        return compte;
    }

    @Override
    public void run() {
        for (int mes = 0; mes < maxAnys * 12; mes++) {
            synchronized (compte) {
                if (mes % 2 == 0) {
                    compte.setSaldo(compte.getSaldo() + aportacio);
                } else {
                    compte.setSaldo(compte.getSaldo() - aportacio);
                }
            }
            try {
                Thread.sleep(rnd.nextInt(esperaMax));
            } catch (InterruptedException e) {
                System.err.println("la espera ha sido interrumpida. " + getName());
                interrupt();
                return;
            }
        }
    }
}
