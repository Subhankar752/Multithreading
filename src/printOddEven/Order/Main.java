package printOddEven.Order;

public class Main {
    public static void main(String[] args) {
        Print print = new Print();

        Thread oddThread = new Thread(() -> {
            try {
                print.printOdd();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }, "OddThread");

        Thread evenThread = new Thread(() -> {
            try {
                print.printEven();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }, "EvenThread");

        evenThread.start();
        oddThread.start();
    }
}
