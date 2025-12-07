package FixedThreadPoolExecutor;

/*
    Requirements recap
    Fixed-size pool
    Submit N tasks
    Collect results using Future
    Graceful shutdown
*/

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class Main {
    private static final int poolSize = 3;
    private static final int tasks = 10;
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        ExecutorService executors = Executors.newFixedThreadPool(poolSize);
        List<Future<Integer>> futures = new ArrayList<>();

        //submit task
        for (int i = 1; i <= tasks; i++) {
            int finalI = i;
            Future<Integer> future = executors.submit(() -> {
                    Thread.sleep(1000);
                    System.out.println("Task " + finalI + " completed");
                    return finalI;
                });

            futures.add(future);
        }

        //get results
        for (Future<Integer> future : futures) {
            System.out.println(future.get());
        }

        //shutdown executor
        executors.shutdown();
    }
}
