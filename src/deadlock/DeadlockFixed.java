package deadlock;

public class DeadlockFixed {
    private static final Object lock1 = new Object();
    private static final Object lock2 = new Object();
    public static void main(String[] args) {
        Thread t1 = new Thread(() -> {
            synchronized (lock1) {
                synchronized (lock2) {
                    System.out.println("Lock acquired by " + Thread.currentThread().getName());
                }
            }
        }, "Thread1");

        Thread t2 = new Thread(() -> {
            synchronized (lock1) {
                synchronized (lock2) {
                    System.out.println("Lock acquired by " + Thread.currentThread().getName());
                }
            }
        },"Thread2");

        t1.start();
        t2.start();
    }
}
