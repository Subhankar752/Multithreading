package printOddEven.NoOrder;

public class Main {
    public static void main(String[] args) {
        Counter counter = new Counter();

        Thread oddThread = new Thread(() -> {
            while (true) {
                int value = counter.getAndIncrement();
                if (value == -1) {
                    break;
                }
                if (value % 2 == 1) {
                    System.out.println("Thread Odd " + value);
                }
            }
        }, "OddThread");

        Thread evenThread = new Thread(() -> {
            while (true) {
                int value = counter.getAndIncrement();
                if (value == -1) {
                    break;
                }
                if (value % 2 == 0) {
                    System.out.println("Thread Even " + value);
                }
            }
        }, "EvenThread");

        evenThread.start();
        oddThread.start();
    }
}
