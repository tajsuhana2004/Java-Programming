package Hashing;

import java.util.*;

public class Tree_Set {

    public class Classroom {
        public static void main(String args[]) {
            TreeSet<String> cities = new TreeSet<>();
            cities.add("Delhi");
            cities.add("Mumbai");
            cities.add("Noida");
            cities.add("Bengaluru");
            cities.add("Delhi"); // duplicate
            System.out.println(cities);
            // [Bengaluru, Delhi, Mumbai, Noida] - alphabetical order

            // Iteration
            for (String city : cities) {
                System.out.println(city);
            }

            System.out.println(cities.contains("Mumbai")); // true
            cities.remove("Noida");
            System.out.println(cities); // [Bengaluru, Delhi, Mumbai]
            System.out.println(cities.size()); // 3
        }
    }
}
