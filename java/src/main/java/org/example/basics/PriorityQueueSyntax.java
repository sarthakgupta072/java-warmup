package org.example.basics;

import java.util.Comparator;
import java.util.PriorityQueue;

public class PriorityQueueSyntax {

    public static void main(String[] args) {
        // Min heap
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        // Max heap
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Comparator.reverseOrder());
        minHeap.add(11);
        minHeap.add(5);
        minHeap.add(7);
        minHeap.add(2);

        System.out.println(minHeap.peek());
        System.out.println(minHeap.poll());
        System.out.println();

        minHeap.forEach(System.out::println);
    }




}
