package org.example.concurrency.basics;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

/**
 * Blcking queues wait for queue to become non-empty while retrieving element,
 * and wait for sapce to become available in the queue while adding an element.
 * It is the backbone of producer consumer pattern
 */
public class BlockingQueuesSyntax {
    BlockingQueue<String> linkedBlockingQueue = new LinkedBlockingQueue<>(); // - preferred implementation.
    // Default is bounded. Can make unbounded too
    // Always specify capacity in Blocking Queue to prevent it from going unbounded

    // For strict memory control, use ArrayBlockingQueue with a default bound
    BlockingQueue<String> arrayBlockingQueue = new ArrayBlockingQueue<>(5);

    // Producer-Consumer problem using queues
    public static void main(String[] args) {
        BlockingQueue<Integer> queue = new LinkedBlockingQueue<>(5);

        Thread producer = new Thread(() -> {
            try {
                for (int i = 0; i <= 10; i++) {
                    Thread.sleep(500);
                    System.out.println("Producer attempting to add: " + i);
                    queue.put(i);
                    System.out.println("Producer successfully added: " + i);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        Thread consumer = new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    for(int i = 0; i <= 10; i++) {
                        Thread.sleep(1000);
                        Integer item = queue.take();
                        System.out.println("Consumer processed: " + i);
                    }
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        });

        producer.start();
        consumer.start();
    }
}
