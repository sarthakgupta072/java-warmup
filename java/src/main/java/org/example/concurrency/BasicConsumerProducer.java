package org.example.concurrency;

import java.util.ArrayDeque;
import java.util.LinkedList;
import java.util.Queue;

public class BasicConsumerProducer {
    private Queue<Integer> queue = new ArrayDeque<>();
    private int capacity = 10;

    public synchronized void put(int item) throws InterruptedException {
        while(queue.size() == capacity) {
            wait();
        }
        queue.offer(item);
        notifyAll();
    }

    public synchronized int take() throws InterruptedException {
        while(queue.isEmpty()) {
            wait();
        }

        int res = queue.poll();
        notifyAll();
        return res;
    }
 }
