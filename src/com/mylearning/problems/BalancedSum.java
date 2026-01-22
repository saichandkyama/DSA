package com.mylearning.problems;

// Sum of one side of array equal to another side for non-empty array
public class BalancedSum {
    public static void main(String[] args){
        int[] numbers = {2, 3, 3, 1,7};
        System.out.println("Length of an array: "+ numbers.length);
        System.out.println(canBalance(numbers));

    }

    private static boolean canBalance(int[] numbers) {
        int totalSum = 0;
        int leftSum = 0;
        for(int num: numbers) {
            totalSum += num;
        }
        for (int i=0; i < numbers.length - 1; i++){
            leftSum = leftSum + numbers[i];
            int rightSum = totalSum - leftSum;
            if (leftSum == rightSum)
                return true;
        }
        return false;
    }

}
