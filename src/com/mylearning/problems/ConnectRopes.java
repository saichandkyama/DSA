package com.mylearning.problems;

import java.util.PriorityQueue;

public class ConnectRopes {
    public static int minCost(int[] ropes) {
        if (ropes == null || ropes.length <= 1) return 0;

        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for (int r : ropes) pq.add(r);

        int total = 0;
        while (pq.size() > 1) {
            int a = pq.poll();
            int b = pq.poll();
            int cost = a + b;
            total += cost;
            pq.add(cost);
        }
        return total;
    }

    public static void main(String[] args) {
        int[] ropes = {4, 3, 2, 6};
        System.out.println(minCost(ropes)); // Output: 29
    }
}
