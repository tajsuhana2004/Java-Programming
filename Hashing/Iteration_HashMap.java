package Hashing;

import java.util.*;

public class Iteration_HashMap {

    public static void main(String args[]) {
        HashMap<String, Integer> hm = new HashMap<>();
        hm.put("India", 100);
        hm.put("China", 150);
        hm.put("US", 50);
        hm.put("Indonesia", 6);
        hm.put("Nepal", 5);

        // Iterate using entrySet
        Set<Map.Entry<String, Integer>> entries = hm.entrySet();
        System.out.println(entries);

        for (Map.Entry<String, Integer> e : entries) {
            System.out.println("key=" + e.getKey() + ", value=" + e.getValue());
        }
    }
}