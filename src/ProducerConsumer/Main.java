package ProducerConsumer;

public class Main {
    public static void main(String[] args) {
        Queue produceConsume = new Queue(10);

        Thread producer = new Thread(() -> {
            for (int i = 1; i <= 10; i++) {
                try {
                    produceConsume.produce(i);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        }, "Producer");

        Thread consumer = new Thread(() -> {
            for (int i = 1; i <= 10; i++) {
                try {
                    produceConsume.consume();
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }

        }, "Consumer");

        producer.start();
        consumer.start();
    }
}
