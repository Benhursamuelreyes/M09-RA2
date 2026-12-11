
public class Forquilla {

    private final int numero;
    private volatile boolean enUs;

    public Forquilla(int numero) {
        this.numero = numero;
        this.enUs = false;
    }

    public int getNumero() {
        return numero;
    }

    public void setEnUs(boolean enUs) {
        this.enUs = enUs;
    }

    public boolean isEnUs() {
        return enUs;
    }

}
