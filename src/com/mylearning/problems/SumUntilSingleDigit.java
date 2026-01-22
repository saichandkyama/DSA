package com.mylearning.problems;

public class SumUntilSingleDigit {
    public static int sumUntilSingleDigit(int num) {
        while (num >= 10) {  // repeat until it's a single digit
            int sum = 0;
            while (num > 0) {
                sum += num % 10;  // extract last digit
                num /= 10;
            }
            num = sum; // replace number with sum of digits
        }
        return num;
    }

    public static void main(String[] args) {
        System.out.println(sumUntilSingleDigit(23458));
        System.out.println(sumUntilSingleDigit(9999));
        System.out.println(sumUntilSingleDigit(1234));
    }
}
