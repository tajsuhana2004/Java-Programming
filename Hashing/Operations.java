package Hashing;

import java.util.*;

public class Operations {

    public static void main(String[] args) {
        // Create
        HashMap<String, Integer> map = new HashMap<>();

        // 1. put(key, value) - add / update
        map.put("India", 150);
        map.put("China", 140);
        map.put("USA", 30);
        System.out.println(map);

        // 2. get(key)
        System.out.println(map.get("India")); // 150
        System.out.println(map.get("Japan")); // null

        // 3. containsKey(key)
        System.out.println(map.containsKey("USA")); // true
        System.out.println(map.containsKey("Japan")); // false

        // 4. remove(key)
        map.remove("China");
        System.out.println(map);

        // 5. size()
        System.out.println(map.size()); // 2

        // 6. isEmpty()
        System.out.println(map.isEmpty()); // false

        // 7. clear()
        map.clear();
        System.out.println(map); // {}
        System.out.println(map.isEmpty()); // true
    }
}
