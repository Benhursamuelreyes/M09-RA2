
public class Associacio {

    private static final int NUMSOCIS = 1000;
    private Soci[] socis;

    public Associacio() {
        socis = new Soci[NUMSOCIS];
        for (int i = 0; i < NUMSOCIS; i++) {
            socis[i] = new Soci();
        }
    }

    public void iniciaCompteTempsSocis() {
        for (Soci s : socis) {
            s.start();
        }
    }

    public void esperaPeriodeSocis() throws InterruptedException {
        for (Soci s : socis) {
            s.join();
        }
    }

    public void mostraBalancComptes() {
        System.out.printf("Saldo: %.2f%n", Compte.getInstance().getSaldo());
    }

    public static void main(String[] args) throws InterruptedException {
        Associacio associacio = new Associacio();
        associacio.iniciaCompteTempsSocis();
        associacio.esperaPeriodeSocis();
        associacio.mostraBalancComptes();
    }

}
