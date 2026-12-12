package com.java.collection;

import java.util.ArrayList;

public class ArrayListDemo {

    public static void main(String[] args) {

        // Create ArrayList
        ArrayList<String> names = new ArrayList<>();

        // Add elements
        names.add("Vinayak");
        names.add("Rahul");
        names.add("Amit");
        names.add("Rohit");

        // Print ArrayList
        System.out.println(names);

        // Access element
        System.out.println(names.get(0));

        // Update element
        names.set(1, "Akash");

        // Remove element
        names.remove("Amit");

        // Print final ArrayList
        System.out.println(names);
    }
}