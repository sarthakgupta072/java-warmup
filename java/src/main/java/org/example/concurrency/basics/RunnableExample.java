package org.example.concurrency.basics;

import java.util.concurrent.atomic.AtomicReference;

/*
Runnable does not return a value (returns void) and it cannot throw checked exceptions
 */
public class RunnableExample {

    public static void main(String[] args) throws InterruptedException {

        Runnable task = new Runnable() {
            @Override
            public void run() {
                try {
                    Thread.sleep(500);
                    System.out.println("Doing my task");
                } catch (Exception e) {

                }

            }
        };

        Thread myWorker = new Thread(task);
        myWorker.start();
        myWorker.join();

        System.out.println("Main thread finsihed");
    }
}
