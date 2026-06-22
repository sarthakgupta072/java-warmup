package org.example.basics;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

public class MapSyntax {

    /*
    Map interface stores key, value mapping

    > HashMap
    - No ordering guarantees
    - O(1) for basic operations
    - Allows one null value key, multiple null values
    > LinkedHashMap
    - Insertion order is maintained
    - O(1) for basic operations
    - Allows one null value key, multiple null values
    > TreeMap
    - Sorted order of keys
    - O(logn) fr basic operations
    - Based on RedBlackTree
    - NO null keys allowed, but allows null values


    Practice
    put
    get
    remove
    containsKey
    containsValue
    getOrDefault
    putIfAbsent
    computeIfAbsent
    merge
    Removing element from map
        - cannot remove it during a forEach loop
        - Java collection tracks a modCount (modificationCount)
        - The for-each loop uses an iterator internally and checks this count on every nextCall
        - The suggested way it to remove using a plain iterator directly
        - Or use ConcurrentHashMap

    Question Practice
    - Group anagrams
     */

    public static void main(String[] args) {
        Map<String, Integer> hashMap = new HashMap<>();
        TreeMap<String, Integer> treeMap = new TreeMap<>();

        treeMap.put("Hello", 1);
        treeMap.put("World", 2);
        treeMap.put("Sarthak", 3);

        System.out.println(treeMap.get("Hello"));

        System.out.println(treeMap.containsKey("Hello"));
        System.out.println(treeMap.containsValue("Hello")); // O(n) operations

        System.out.println(treeMap.getOrDefault("Gupta", 9));



        treeMap.putIfAbsent("Helo", 5);
        System.out.println(treeMap.get("Hello"));
        String s = "gupta";
        // Compute value if absent. Used in map
        treeMap.computeIfAbsent("Gupta", k -> 100);
        System.out.println(treeMap.get("Gupta"));

        // Merge
        // Skipping for now
        System.out.println();
        // Iterating on map
        for(Map.Entry<String, Integer> entry: treeMap.entrySet()) {
            System.out.println(entry.getKey() + " " + entry.getValue());
        }

        System.out.println();
        // foreach
        treeMap.forEach((key, value) -> System.out.println(key + ":" + value));

        // Iterator
        for (Map.Entry<String, Integer> entry : treeMap.entrySet()) {
            System.out.println(entry.getKey() + ":" + entry.getValue());
        }
        System.out.println();
        // Removing an element
        Iterator<Map.Entry<String, Integer>> it = treeMap.entrySet().iterator();
        while(it.hasNext()) {
            if (it.next().getKey().equals("Hello")) {
                it.remove();
            }
        }
        System.out.println();
        treeMap.forEach((key, value) -> System.out.println(key + ":" + value));
        System.out.println();
        treeMap.entrySet().removeIf(entry -> entry.getValue() == 3);
        treeMap.forEach((key, value) -> System.out.println(key + ":" + value));


    }
}
