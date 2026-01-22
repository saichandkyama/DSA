package com.mylearning.algorithms;

import java.util.Arrays;

/**
 * This is Quick sort Lomuto Partitioning. When we take last element as a pivot then we can call it as Lomuto Partitioning.
 * In Lomuto partitioning elements will be partitioned in a way that elements less than pivot will
 * be partitioned to left of the pivot and greater than pivot will be partitioned to the right of the pivot
 */
public class QuickSortLomuto {
    public static void main(String[] args){
        int a[] = {25, 7, 3, 9, 13, 10};
        int h = a.length-1;
        quickSort(a, 0, h);
        System.out.println("After Sorting the Array "+Arrays.toString(a));
    }

    private static void quickSort(int[] a, int l, int h) {
        if(l<h){
            int pi = partitioning(a, l, h);
            quickSort(a, l, pi-1);
            quickSort(a, pi+1, h);
        }
    }

    private static int partitioning(int[] a, int l, int h) {
        int j = l;
        int pivot = a[h];
        for(int i = l; i<a.length-1;i++){
            if(a[i]<pivot){
                int temp = a[j];
                a[j] = a[i];
                a[i] = temp;
                j++;
            }
        }
        int tem = a[j];
        a[j] = pivot;
        a[h] = tem;
        System.out.println("After partitioning "+ Arrays.toString(a));
        return j;
    }
}
