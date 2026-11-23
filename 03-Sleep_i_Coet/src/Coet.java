
import java.util.Scanner;

public class Coet {

    private static final int NUM_MOTORS = 4;
    private Motor[] motors;

    public Coet() {
        motors = new Motor[NUM_MOTORS];
        for (int i = 0; i < motors.length; i++) {
            motors[i] = new Motor(i);
        }
    }

    public void arranca() {
        for (Motor m : motors) {
            m.start();
        }
    }

    public void passaAPotencia(int p) {
        if (p < 0 || p > 10) {
            throw new IllegalArgumentException("Potència fora de rang: " + p);
        }
        System.out.println("Passant a potència " + p);
        for (Motor m : motors) {
            m.setPotencia(p);
        }
    }

    public static void main(String[] args) {
        Coet coet = new Coet();
        coet.arranca();

        Scanner sc = new Scanner(System.in);
        int p;

        do {
            p = sc.nextInt();
            try {
                coet.passaAPotencia(p);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        } while (p != 0);
    }
}
