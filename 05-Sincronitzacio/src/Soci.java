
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
        // TODO Auto-generated method stub
    }
}
