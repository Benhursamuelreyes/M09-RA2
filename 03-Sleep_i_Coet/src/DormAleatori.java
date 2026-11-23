
public class DormAleatori extends Thread {

    private long instantCreacio;

    public DormAleatori(String nom) {
        super(nom);
        this.instantCreacio = System.currentTimeMillis();
    }

    @Override
    public void run() {
        for (int i = 0; i < 10; i++) {
            int interval = (int) (Math.random() * 1000);
            long total = System.currentTimeMillis() - instantCreacio;

            System.out.printf("%-4s(%d) a dormir %4dms total %5dms%n",
                    getName(), i, interval, total);

            try {
                Thread.sleep(interval);
            } catch (InterruptedException e) {
                System.err.println(getName() + " interrumpido");
                interrupt();
                return;
            }
        }
    }

    public static void main(String[] args) {
        DormAleatori joan = new DormAleatori("Joan");
        DormAleatori pep = new DormAleatori("Pep");

        joan.start();
        pep.start();

        System.out.println("-- Fi de main -----------");
    }
}
