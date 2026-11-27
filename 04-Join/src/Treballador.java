
import java.util.Random;

public class Treballador extends Thread {

    private int edat_actual;
    private float cobrat;
    private Random rnd;
    private final float sou_anual_brut;
    private final int edat_inici_treball;
    private final int edat_fi_treball;

    public Treballador(String nom, float sou_anual_brut, int edat_inici, int edat_fi) {
        super(nom);
        this.edat_actual = 0;
        this.cobrat = 0.0f;
        this.sou_anual_brut = sou_anual_brut;
        this.edat_inici_treball = edat_inici;
        this.edat_fi_treball = edat_fi;
        this.rnd = new Random();
    }

    public int getEdat() {
        return edat_actual;
    }

    public float getCobrat() {
        return cobrat;
    }

    public void cobra() {
        cobrat += sou_anual_brut / 12;
    }

    public void pagaImpostos() {
        cobrat -= (sou_anual_brut / 12) * 0.24f;
    }

    @Override
    public void run() {
        for (edat_actual = edat_inici_treball; edat_actual < edat_fi_treball; edat_actual++) {
            for (int mes = 0; mes < 12; mes++) {
                cobra();
                pagaImpostos();
            }
        }
    }
}
