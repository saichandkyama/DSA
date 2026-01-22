package com.mylearning.algorithms;

import java.util.Arrays;

public class BubbleSortAlgo {
    public static void main(String[] args){
//        int a[] = {5, 9, 1, 6, 8, 2};
        int a[] = {2, 4, 6, 8, 10}; // sorted
        System.out.println("Before sorting: " + Arrays.toString(a));
        sort(a);
    }
    // Bubble sort compares the adjacent elements and swaps elements in order to achieve complete sorting
    public static void sort(int a[]){
        for(int j=0;j<a.length-1;j++){
            boolean isSorted = true;
            for(int i=0;i<a.length-1;i++){
                if(a[i]>a[i+1]){
                    isSorted = false;
                    int temp = a[i];
                    a[i] =a[i+1];
                    a[i+1] = temp;
                }
            }
            // This condition will help for the elements which are already given in sorted order
            if (isSorted){
                break;
            }
        }
        System.out.println("After sorting: " + Arrays.toString(a));
    }
}
// Time complexity of Bubble Sorting Algorithm is O(n) (When <n)
