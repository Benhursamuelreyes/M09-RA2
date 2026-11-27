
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

    @Override
    public void run() {
        //vasio
    }
}
