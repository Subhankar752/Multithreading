package printOddEven.NoOrder;

public class Counter {
    private int num = 1;
    private final int max = 100;

    public synchronized int getAndIncrement() {
        if (num > max) {
            return -1;
        }
        return num++;
    }
}
