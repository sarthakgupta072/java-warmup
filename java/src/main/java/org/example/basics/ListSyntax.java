package org.example.basics;



import java.util.*;

public class ListSyntax {

    static class Person {
        String name;
        int age;

        Person(String name, int age) {
            this.name = name;
            this.age = age;
        }

        public String getName() {
            return this.name;
        }

        public String toString() {
            return this.name;
        }
    }


    public static void main(String[] args) {
        List<String> names = new ArrayList<>();
        List<Integer> numbers = new LinkedList<>(Arrays.asList(3, 1, 4, 12, 5, 2, 1, 4)); // Not needed in most of the cases
        // add to the list
        names.add("Sarthak");
        names.add("Muskan");
        System.out.println(names);

        // add element at the end
        names.add(0, "Gupta");
        System.out.println(names);

        // Remove by value
//        names.remove("Gupta");
//        System.out.println(names);

        // Get element by index
        String el = names.get(0);
        System.out.println(el);

        // Update element
        names.set(0, "Lala");
        System.out.println(names);

        // Check contains
        System.out.println(names.contains("muskan"));

        // Check contains using streams (bonus)
        System.out.println(names.stream().anyMatch("muskan"::equalsIgnoreCase));

        // Find index of an element
        System.out.println(names.indexOf("Muskan"));

        // Sort ascending
        names.sort(null);
        numbers.sort(Comparator.naturalOrder());

        System.out.println(names);
        System.out.println(numbers);
        // same thing
        Collections.sort(names);
        System.out.println(names);

        // Sorting in objects
        Person p1 = new Person("Hello", 12);
        Person p2 = new Person("World", 12);
        List<Person> people = new ArrayList<>();
        people.add(p1);
        people.add(p2);


        people.sort(new Comparator<Person>() {
            @Override
            public int compare(Person o1, Person o2) {
                return o1.name.compareTo(o2.name);
            }
        });
        // Descending order
        people.sort(Comparator.comparing(Person::getName).reversed());

        for(Person p: people) {
            System.out.println(p.getName());
        }

        // Reverse an array

        Collections.reverse(numbers);
        // donot used reversed

        System.out.println(numbers);

        // Iteration
        // Using for looop

        for(int i = 0; i < numbers.size(); i++) {
            System.out.print(numbers.get(i));
        }
        // enhanced for loop
        for(int num: numbers) {
            System.out.print(num);
        }

        System.out.println();

        // Iterator
        Iterator<Integer> it = numbers.iterator();

        while(it.hasNext()) {
            System.out.print(it.next() + " ");
        }
        System.out.println();

        numbers.stream().forEach(item -> System.out.print(item + " "));




    }

}
