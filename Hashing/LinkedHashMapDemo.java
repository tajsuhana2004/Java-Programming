package Hashing;

import java.util.*;

public class LinkedHashMapDemo {

    public static void main(String args[]) {
        LinkedHashMap<String, Integer> lhm = new LinkedHashMap<>();
        lhm.put("India", 100);
        lhm.put("China", 150);
        lhm.put("US", 50);
        lhm.put("Indonesia", 6);
        lhm.put("Nepal", 5);

        // Iterate
        Set<String> keys = lhm.keySet();
        System.out.println(keys);

        for (String k : keys) {
            System.out.println("key=" + k + ", value=" + lhm.get(k));
        }
    }
}
