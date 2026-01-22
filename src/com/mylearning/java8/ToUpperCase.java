package com.mylearning.java8;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class ToUpperCase {
    public static void main(String[] args){
        List<String> names = Arrays.asList("saichand", "pooja", "sriyaan");
        List<String> upperCaseNames = names
                                     .stream()
                                     .map(String::toUpperCase)
                                     .collect(Collectors.toList());
        System.out.println("Uppercase names: "+ upperCaseNames);
    }
}
