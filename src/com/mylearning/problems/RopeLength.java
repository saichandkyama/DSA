package com.mylearning.problems;

import java.util.PriorityQueue;

public class RopeLength {
    public static void main(String[] args) {
        int[] ropes = new int[]{2, 4, 3, 6};
        System.out.println(minCost(ropes));
    }
    public static int minCost(int[] ropes) {
        if (ropes == null || ropes.length <= 1)
            return 0;
        int totalCost = 0;
        PriorityQueue<Integer> pqRopes = new PriorityQueue();
        for(int rope: ropes)
            pqRopes.add(rope);
        while(pqRopes.size()>1){
            int a = pqRopes.poll();
            int b = pqRopes.poll();
            int ropesLength = a+b;
            totalCost += ropesLength;
            pqRopes.add(ropesLength);
        }
        return totalCost;

    }
}
