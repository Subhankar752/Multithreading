package printOddEven.NoOrder;
import java.lang.*;
public class EvenThread implements Runnable {

    private Counter counter;
    EvenThread(Counter counter) {
        this.counter = counter;
    }

    @Override
    public void run() {
        while (true) {
            int value = counter.getAndIncrement();
            if (value == -1) {
                break;
            }
            if (value % 2 == 0) {
                System.out.println("Thread Even " + value);
            }
        }
    }
}
