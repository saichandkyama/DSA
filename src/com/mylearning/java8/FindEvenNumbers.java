package com.mylearning.java8;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class FindEvenNumbers {
    public static void main(String[] args){
        List<Integer> numbers = Arrays.asList(20,23,40,45,60);
         List<Integer> evenNumbers = numbers.stream().filter(n -> n%2==0).collect(Collectors.toList());
         System.out.println(evenNumbers);
    }
}
