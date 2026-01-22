package com.mylearning.problems;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ExcludePermutations {
    public static void main(String[] args) {
        int[] arr = {0, 1, 2};
        List<List<Integer>> results = new ArrayList<>();
        permute(arr, 0, results);

        // Exclude original {0,1,2}
        results.remove(Arrays.asList(0, 1, 2));

        // Print output
        for (List<Integer> list : results) {
            System.out.println(list);
        }
    }

    private static void permute(int[] arr, int index, List<List<Integer>> results) {
        if (index == arr.length) {
            List<Integer> list = new ArrayList<>();
            for (int num : arr) list.add(num);
            results.add(list);
            return;
        }

        for (int i = index; i < arr.length; i++) {
            swap(arr, i, index);
            permute(arr, index + 1, results);
            swap(arr, i, index); // backtrack
        }
    }

    private static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

}
