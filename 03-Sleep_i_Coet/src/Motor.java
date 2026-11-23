
public class Motor extends Thread {

    private volatile boolean haArrencat;
    private int numMotor;
    private volatile int potenciaObjectiu;
    private int potenciaActual;

    public Motor(int numMotor) {
        this.numMotor = numMotor;
        this.potenciaObjectiu = 0;
        this.potenciaActual = 0;
        this.haArrencat = false;
    }

    public void setPotencia(int p) {
        potenciaObjectiu = p;
        haArrencat = true;
    }

    @Override
    public void run() {
        while (true) {
            try {
                Thread.sleep(1000 + (int) (Math.random() * 1001));
            } catch (InterruptedException e) {
                System.err.println("Motor " + numMotor + " interrumpido");
                interrupt();
                return;
            }

            if (potenciaActual < potenciaObjectiu) {
                potenciaActual++;
                System.out.println("Motor " + numMotor + ": Incre. Objectiu: " + potenciaObjectiu + " Actual: " + potenciaActual);
            } else if (potenciaActual > potenciaObjectiu) {
                potenciaActual--;
                System.out.println("Motor " + numMotor + ": Decre. Objectiu: " + potenciaObjectiu + " Actual: " + potenciaActual);
            } else if (haArrencat) {
                System.out.println("Motor " + numMotor + ": FerRes Objectiu: " + potenciaObjectiu + " Actual: " + potenciaActual);
            }
            if (haArrencat && potenciaObjectiu == 0 && potenciaActual == 0) {
                return;
            }
        }
    }
}
