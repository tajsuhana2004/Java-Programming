package GreedyAlgorithms;

import java.util.*;

public class MinimumAbsolute {
    public static void main(String args[]) {
        int A[] = { 1, 2, 3 };
        int B[] = { 2, 1, 3 };

        Arrays.sort(A);
        Arrays.sort(B);

        int MinDiff = 0;

        for (int i = 0; i < A.length; i++) {
            MinDiff += Math.abs(A[i] - B[i]);
        }

        System.out.println("Min absolute diff of pairs = " + MinDiff);
    }
}