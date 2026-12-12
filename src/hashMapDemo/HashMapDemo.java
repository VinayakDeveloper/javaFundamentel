package hashMapDemo;

import java.util.HashMap;

public class HashMapDemo {

    public static void main(String[] args) {

        // Create HashMap
        HashMap<Integer, String> map = new HashMap<>();

        // Add elements
        map.put(101, "Vinayak");
        map.put(102, "Rahul");
        map.put(103, "Amit");
        map.put(104, "Rohit");

        // Print HashMap
        System.out.println(map);

        // Get value using key
        System.out.println(map.get(101));

        // Remove element
        map.remove(103);

        // Check key exists
        System.out.println(map.containsKey(102));

        // Check value exists
        System.out.println(map.containsValue("Rahul"));

        // Print final HashMap
        System.out.println(map);
    }
}