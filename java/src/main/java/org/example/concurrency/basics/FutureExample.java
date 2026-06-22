package org.example.concurrency.basics;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class FutureExample {

    public static void main(String[] args) throws Exception {
        ExecutorService executor = Executors.newFixedThreadPool(5);
        Future<Integer> future = executor.submit(() -> {  // This block is a callable instance
            Thread.sleep(500);
            return 42;
        });

        System.out.println(future.isDone());
        Integer result = future.get();
        System.out.println(result);
        System.out.println(future.isDone());
        System.out.println(future.isCancelled());

        executor.shutdown(); // Stops taking new tasks, Complete existing tasks. The threads are non-daemon thread that are created as part of the thread pool
    }
}
