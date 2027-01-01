package Hashing;

import java.util.*;

public class Linked_HashSet {
    public static void main(String args[]) {
        LinkedHashSet<String> cities = new LinkedHashSet<>();
        cities.add("Delhi");
        cities.add("Mumbai");
        cities.add("Noida");
        cities.add("Bengaluru");
        cities.add("Delhi");

        System.out.println(cities);
        // [Delhi, Mumbai, Noida, Bengaluru]

        // Iteration
        for (String city : cities) {
            System.out.println(city);
        }

        System.out.println(cities.contains("Mumbai")); // true
        cities.remove("Noida");
        System.out.println(cities); // [Delhi, Mumbai, Bengaluru]
        System.out.println(cities.size()); // 3
    }
}