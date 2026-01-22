package com.mylearning.problems;

public class SumOfDigits {
    public static void main(String[] args){
        int n = 9875;
        int k;
        int result = sumOfDigits(n);
        System.out.println("Sum of all digits in a given number: "+ result);


    }

    public static int sumOfDigits(int n){
        int result = 0;
        int number;
        int digit = 0;
        for (int j = 0; j==4; j++){
            digit = n % 10;
            result += digit;
//            number = n/10;
        }
        System.out.println("Reminder: "+ digit);
        return result;
    }
}
