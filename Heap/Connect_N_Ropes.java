package Heap;

import java.util.PriorityQueue;

public class Connect_N_Ropes {

    public static int minCost(int[] ropes) {
        PriorityQueue<Integer> pq = new PriorityQueue<>();

        for (int rope : ropes) {
            pq.add(rope);
        }

        int cost = 0;

        while (pq.size() > 1) {
            int first = pq.remove();
            int second = pq.remove();

            cost += first + second;
            pq.add(first + second);
        }

        return cost;
    }

    public static void main(String args[]) {
        int ropes[] = { 2, 4, 3 };
        System.out.println(minCost(ropes));
    }
}
