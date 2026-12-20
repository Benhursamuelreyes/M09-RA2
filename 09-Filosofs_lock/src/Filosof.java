
import java.util.Random;

public class Filosof extends Thread {

    private Forquilla forquillaEsquerra;
    private Forquilla forquillaDreta;
    private int gana;
    private long iniciGana;
    private long fiGana;
    private Random rnd;

    public Filosof(String nom) {
        super(nom);
        this.gana = 0;
        this.iniciGana = System.currentTimeMillis();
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

    public int calcularGana() {
        fiGana = System.currentTimeMillis();
        gana = (int) ((fiGana - iniciGana) / 1000);
        return gana;
    }

    public void resetGana() {
        iniciGana = System.currentTimeMillis();
        gana = 0;
    }

    public void agafarForquillaEsquerra() {
        forquillaEsquerra.agafar();
    }

    public void dixarForquilles() {
        System.out.println(getName() + " deixa les forquilles");
        forquillaDreta.deixar();
        forquillaEsquerra.deixar();
    }

    public void agafarForquillaDreta() {
        forquillaDreta.agafar();
    }

    public void agafarForquilles() {
        agafarForquillaEsquerra();
        agafarForquillaDreta();
        System.out.println(getName() + " té forquilles esq(" + forquillaEsquerra.getNum()
                + ") dreta(" + forquillaDreta.getNum() + ")");
    }

    public void menjar() throws InterruptedException {
        agafarForquilles();
        System.out.println(getName() + " menja amb gana " + calcularGana());
        Thread.sleep(1000 + rnd.nextInt(1001));
        System.out.println(getName() + " ha acabat de menjar");
        resetGana();
        dixarForquilles();
    }

    public void pensar() throws InterruptedException {
        System.out.println(getName() + " pensant");
        resetGana();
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
