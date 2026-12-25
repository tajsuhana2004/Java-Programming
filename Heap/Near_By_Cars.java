package Heap;

import java.util.PriorityQueue;

public class Near_By_Cars {

    static class Point implements Comparable<Point> {
        int x;
        int y;
        int distSq;

        public Point(int x, int y, int distSq) {
            this.x = x;
            this.y = y;
            this.distSq = distSq;
        }

        @Override
        public int compareTo(Point p2) {
            return this.distSq - p2.distSq; // ascending
        }
    }

    public static void main(String args[]) {
        int pts[][] = { { 3, 3 }, { 5, -1 }, { -2, 4 } };
        int K = 2;

        // Max Heap - reverse order
        PriorityQueue<Point> pq = new PriorityQueue<>(
                (p1, p2) -> p2.distSq - p1.distSq);

        for (int i = 0; i < pts.length; i++) {
            int distSq = pts[i][0] * pts[i][0] + pts[i][1] * pts[i][1];
            pq.add(new Point(pts[i][0], pts[i][1], distSq));

            if (pq.size() > K) {
                pq.remove();
            }
        }

        // nearest K cars
        while (!pq.isEmpty()) {
            System.out.println("(" + pq.peek().x + "," + pq.peek().y + ")");
            pq.remove();
        }
    }
}
