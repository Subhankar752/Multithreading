package printOddEven.Order;

public class Print {
    int num = 1;
    final int max = 100;

    public synchronized void printOdd() throws InterruptedException {
        //while in case multiple threads try to wake it up and the value does not satisfy.
        while (num <= max) {
            if (num % 2 == 0) {
                wait();
            }
            else {
                System.out.println(Thread.currentThread().getName() + " " + num);
                num++;
                notifyAll();
            }
        }
    }

    public synchronized void printEven() throws InterruptedException {
        while (num <= max) {
            if (num % 2 == 1) {
                wait();
            }
            else {
                System.out.println(Thread.currentThread().getName() + " " + num);
                num++;
                notifyAll();
            }
        }
    }
}
