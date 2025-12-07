package CompletableFuture;

import java.util.concurrent.*;

/*
What this demonstrates
supplyAsync → async computation
thenApply → synchronous transformation
thenAccept → consume result (no return)
exceptionally → centralized error handling
Non-blocking pipeline
*/

public class Main {
    public static void main(String[] args) {
        CompletableFuture
                .supplyAsync(() -> {
                    sleep(500);
                    System.out.println("Fetching data from " +
                            Thread.currentThread().getName());
                    return 10;
                })
                .thenApply(result -> {
                    System.out.println("Transforming data");
                    return result * 2;
                })
                .thenAccept(result -> {
                    System.out.println("Final Result: " + result);
                })
                .exceptionally(ex -> {
                    System.out.println("Error occurred: " + ex.getMessage());
                    return null;
                });

        // Prevent main thread from exiting early
        sleep(2000);
    }

    static void sleep(long ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}

