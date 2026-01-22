package com.mylearning.java8;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class RemoveDuplicateNumbers {
    public static void main(String[] args) {
        //Remove duplicate numbers
        List<Integer> numbers = Arrays.asList(5, 6, 5, 8, 9, 8, 2);
        List<Integer> distincNumbers = numbers.stream().distinct().collect(Collectors.toList());
        System.out.println("Numbers after removing duplicate numbers: "+ distincNumbers);
    }
}
