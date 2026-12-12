
import java.util.Random;

public class Filosof extends Thread {

    private Forquilla forquillaEsquerra;
    private Forquilla forquillaDreta;
    private int gana;
    private Random rnd;

    public Filosof(String nom) {
        super(nom);
        this.gana = 0;
        this.rnd = new Random();
    }

    public void setForquillaEsquerra(Forquilla f) {
        this.forquillaEsquerra = f;
    }

    public void setForquillaDreta(Forquilla f) {
        this.forquillaDreta = f;
    }

    public Forquilla getForquillaEsquerra() {
        return forquillaEsquerra;
    }

    public Forquilla getForquillaDreta() {
        return forquillaDreta;
    }

    public void menjar() throws InterruptedException {
        while (true) {
            if (!forquillaEsquerra.isEnUs()) {
                forquillaEsquerra.setEnUs(true);
                System.out.println("Filòsof: " + getName() + " agafa la forquilla esquerra " + forquillaEsquerra.getNumero());

                if (!forquillaDreta.isEnUs()) {
                    forquillaDreta.setEnUs(true);
                    System.out.println("Filòsof: " + getName() + " agafa la forquilla dreta " + forquillaDreta.getNumero());
                    System.out.println("Filòsof: " + getName() + " menja");

                    Thread.sleep(1000 + rnd.nextInt(1001));
                    System.out.println("Filòsof: " + getName() + " ha acabat de menjar");

                    forquillaEsquerra.setEnUs(false);
                    forquillaDreta.setEnUs(false);
                    gana = 0;
                    return;
                }
                forquillaEsquerra.setEnUs(false);
                System.out.println("Filòsof: " + getName() + " deixa l'esquerra("
                        + forquillaEsquerra.getNumero() + ") i espera (dreta ocupada)");
            }
            gana++;
            System.out.println("Filòsof: " + getName() + " gana=" + gana);
            Thread.sleep(500 + rnd.nextInt(501));
        }
    }

    public void pensar() throws InterruptedException {
        System.out.println("Filòsof: " + getName() + " pensant");
        Thread.sleep(1000 + rnd.nextInt(1001));
    }

    @Override
    public void run() {
        try {
            while (true) {
                menjar();
                pensar();
            }
        } catch (InterruptedException e) {
            System.err.println(getName() + " interrumpido");
            interrupt();
        }
    }
}
