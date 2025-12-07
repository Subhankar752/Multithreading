package printOddEven.NoOrder;

public class OddThread implements Runnable {
    private Counter counter;

    OddThread(Counter counter) {
        this.counter = counter;
    }
    @Override
    public void run() {
        while (true) {
            int value = counter.getAndIncrement();
            if (value == -1) {
                break;
            }
            if (value % 2 == 1) {
                System.out.println("Thread Even " + value);
            }
        }
    }
}
