package Hashing;

import java.util.*;

public class Iteration_On_HashSet {

    public static void main(String args[]) {
        HashSet<String> cities = new HashSet<>();
        cities.add("Delhi");
        cities.add("Mumbai");
        cities.add("Noida");
        cities.add("Bengaluru");

        // Method 1: Iterator
        Iterator it = cities.iterator();
        while (it.hasNext()) {
            System.out.println(it.next());
        }

        System.out.println("---");

        // Method 2: For-each loop
        for (String city : cities) {
            System.out.println(city);
        }
    }
}
