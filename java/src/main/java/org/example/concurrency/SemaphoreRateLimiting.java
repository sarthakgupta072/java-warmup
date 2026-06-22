package org.example.concurrency;

import java.util.concurrent.Semaphore;

public class SemaphoreRateLimiting {
    Semaphore semaphore = new Semaphore(5);

    public void executeExpensiveCall(Runnable task) throws InterruptedException {
        semaphore.acquire();
        try {
            task.run();
        } finally {
            semaphore.release();
        }
    }
}
