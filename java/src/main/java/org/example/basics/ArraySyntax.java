package org.example.basics;

import java.util.Arrays;

public class ArraySyntax {
    public static void main(String[] args) {
        int [] arr = {3, 5, 1};

        for(int i = 0; i < arr.length; i+=1) {
            System.out.print(arr[i] + ",");
        }
        System.out.println();

        for(int num : arr) {
            System.out.print(num + ", ");
        }

        System.out.println();

        Arrays.sort(arr);
        System.out.println(Arrays.toString(arr));
        System.out.println();

    }
}
