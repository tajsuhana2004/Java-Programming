package Hashing;

import java.util.*;

public class Hash_Set {

    public static void main(String args[]) {
        HashSet<Integer> set = new HashSet<>();

        // Add
        set.add(1);
        set.add(2);
        set.add(3);
        set.add(1); // duplicate, add nahi hoga
        System.out.println(set); // [1, 2, 3]

        // Contains - check karo element hai ya nahi
        System.out.println(set.contains(2)); // true
        System.out.println(set.contains(5)); // false

        // Remove
        set.remove(2);
        System.out.println(set); // [1, 3]

        // Size
        System.out.println(set.size()); // 2

        // isEmpty
        System.out.println(set.isEmpty()); // false

        // Clear - saare element hata do
        set.clear();
        System.out.println(set.isEmpty()); // true
    }
}
