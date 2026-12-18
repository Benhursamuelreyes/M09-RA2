
import java.util.Random;

public class Filosof extends Thread {

    private Forquilla forquillaEsquerra;
    private Forquilla forquillaDreta;
    private int gana;
    private Random rnd;
    private final int num;

    public Filosof(int num) {
        super("Fil" + num);
        this.num = num;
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

    public void agafarForquillaEsquerra() throws InterruptedException {
        synchronized (forquillaEsquerra) {
            while (forquillaEsquerra.getPropietari() != Forquilla.LLIURE) {
                System.out.println(getName() + " espera forquilla esq en mans de:" + forquillaEsquerra.getPropietari());
                forquillaEsquerra.wait();
            }
            forquillaEsquerra.setPropietari(num);
        }
    }

    public void dixarForquilles() {
        synchronized (forquillaEsquerra) {
            forquillaEsquerra.setPropietari(Forquilla.LLIURE);
            forquillaEsquerra.notifyAll();
        }
        synchronized (forquillaDreta) {
            forquillaDreta.setPropietari(Forquilla.LLIURE);
            forquillaDreta.notifyAll();
        }
    }

    public boolean agafarForquillaDreta() {
        synchronized (forquillaDreta) {
            if (forquillaDreta.getPropietari() == Forquilla.LLIURE) {
                forquillaDreta.setPropietari(num);
                return true;
            }
            return false;
        }
    }

    public void agafarForquilles() throws InterruptedException {
        while (true) {
            System.out.println(getName() + " intenta agafar forquilla esquerra");
            agafarForquillaEsquerra();
            if (agafarForquillaDreta()) {
                System.out.println(getName() + " té forquilles esq(" + forquillaEsquerra.getNumero()
                        + ") dreta(" + forquillaDreta.getNumero() + ") i gana:" + gana);
                return;
            }
            synchronized (forquillaEsquerra) {
                forquillaEsquerra.setPropietari(Forquilla.LLIURE);
                forquillaEsquerra.notifyAll();
            }
            gana++;
            Thread.sleep(500 + rnd.nextInt(501));
        }
    }

    public void menjar() throws InterruptedException {
        agafarForquilles();
        gana = 0;
        System.out.println(getName() + " menja");
        Thread.sleep(1000 + rnd.nextInt(1001));
        System.out.println(getName() + " ha acabat de menjar");
        dixarForquilles();
    }

    public void pensar() throws InterruptedException {
        System.out.println(getName() + " pensant");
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
