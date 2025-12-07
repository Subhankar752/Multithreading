package ProducerConsumer;

import java.util.LinkedList;

public class Queue {
    private final java.util.Queue<Integer> queue;
    private final int size;

    Queue(int size) {
        this.size = size;
        queue = new LinkedList<>();
    }

    public synchronized void produce(int item) throws InterruptedException {
            while (queue.size() == size) {
                wait();
            }

            queue.add(item);
            System.out.println("Produced " + item + " by " + Thread.currentThread().getName());
            notifyAll();
    }

    public synchronized int consume() throws InterruptedException {
        while (queue.size() == 0) {
            wait();
        }

        int val = queue.remove();
        System.out.println("Consumed " + val + " by " + Thread.currentThread().getName());
        notifyAll();
        return val;
    }
}
