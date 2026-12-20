
import java.util.concurrent.locks.ReentrantLock;

public class Forquilla {

    private final ReentrantLock bloqueig;
    private final int num;

    public Forquilla(int numero) {
        this.num = numero;
        bloqueig = new ReentrantLock(true);
    }

    public int getNum() {
        return num;
    }

    public void agafar() {
        bloqueig.lock();
    }

    public void deixar() {
        bloqueig.unlock();
    }
}
