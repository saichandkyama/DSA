package com.mylearning.java8;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class SumOfElements {
    public static void main(String[] args){
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        Optional<Integer> sum  = numbers.stream().reduce((num1, num2) -> num1+num2);
        System.out.println("Sum of all the elements: "+sum);
    }
}
