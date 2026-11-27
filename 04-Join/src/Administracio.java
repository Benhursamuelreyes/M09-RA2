
public class Administracio {

    private static final int NUM_POBLACIO_ACTIVA = 50;
    private static final float SOU_ANUAL = 25000;
    private static final int EDAT_INICI = 20;
    private static final int EDAT_FI = 65;
    private Treballador[] poblacio_activa;

    public Administracio() {
        poblacio_activa = new Treballador[NUM_POBLACIO_ACTIVA];
        for (int i = 0; i < NUM_POBLACIO_ACTIVA; i++) {
            poblacio_activa[i] = new Treballador("Ciutadà-" + i, SOU_ANUAL, EDAT_INICI, EDAT_FI);
        }
    }

    public static void main(String[] args) throws InterruptedException {
        Administracio admin = new Administracio();
        for (Treballador t : admin.poblacio_activa) {
            t.start();
        }
        for (Treballador t : admin.poblacio_activa) {
            t.join();
        }
        for (Treballador t : admin.poblacio_activa) {
            System.out.printf("%-10s -> edat: %d / total: %.2f%n", t.getName(), t.getEdat(), t.getCobrat());
        }
    }
}
