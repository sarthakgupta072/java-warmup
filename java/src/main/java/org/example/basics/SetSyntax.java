package org.example.basics;

import java.util.*;

public class SetSyntax {
    /*

    It is used to store unique elements

    3 implementations of of Set interface

    > HashSet
    - No order guarantees
    - Backed by hashmap
    - O(1) fir add, remove and contains
    - Allows only one null element

    > LinkedHashSet
    - Preserves insertion order
    - Backed by LinkedHashMap
    - O(1) time but slower than HashSet due to linkedlist maintainance
    - Allows only one null element

    >TreeSet
    - Maintains sorted order
    - Backed by TreeMap (Red-black tree)
    - O(logn) for add, remove and contains
    - Does not allow null elements
     */

    public static void main(String[] args) {
        Set<Integer> hashSet = new HashSet<>();
        Set<Integer> linkedHashSet = new LinkedHashSet<>();
        TreeSet<Integer> treeSet = new TreeSet<>();

        // Add elements
        hashSet.add(1);
        hashSet.add(9);

        treeSet.add(5);
        treeSet.add(2);
        treeSet.add(12);
        treeSet.add(0);
        treeSet.add(3);
        treeSet.add(15);

        hashSet.forEach(System.out::println);
        System.out.println();

        hashSet.add(1);
        treeSet.forEach(System.out::println);

        System.out.println(treeSet.contains(5));


        Iterator<Integer> it = treeSet.iterator();
        while(it.hasNext()) {
            System.out.println(it.next());
        }


        // First and last element of tree set
        System.out.println(treeSet.first()); // Not part of Set interface. Use TreeSet directly
        System.out.println(treeSet.last());

        // Tree set operation
        // lower - find element strictly less than an el
        // floor - find element  less equal to an el
        // ceiling - find element greater equal to an el
        // higher - find element strictly greater than an el
        System.out.println("lower " + treeSet.lower(5));
        System.out.println("higher " + treeSet.higher(15)); // no one greater than 15
        System.out.println("floor " + treeSet.floor(5));
        System.out.println("ceiling " + treeSet.ceiling(6));



    }
}
