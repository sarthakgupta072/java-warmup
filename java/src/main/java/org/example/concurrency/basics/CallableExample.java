package org.example.concurrency.basics;

import java.util.concurrent.*;
/*
Callable returns a value of a particular type. It can throw checked exceptions.
It can be called using new ExecutorService which creates a threadpool
 */

public class CallableExample {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        Callable<Double> fetchBalanceTask = new Callable<Double>() {
            @Override
            public Double call() throws Exception {
                Thread.sleep(1000);
                return 15000.0;
            }
        };

//        Thread t1 = new Thread(fetchBalanceTask); -> wrong. Cox thread accepts Runnable

        ExecutorService executorService = Executors.newFixedThreadPool(2);

        Future<Double> future = executorService.submit(fetchBalanceTask);

        System.out.println("Doing other work");

        double result = future.get(); // Blocking call. To make it non-blocking, use CompletableFuture


        System.out.println(result);

        System.out.println("Doing some work");
        executorService.shutdown();
        System.out.println("Main thread");


    }
}
