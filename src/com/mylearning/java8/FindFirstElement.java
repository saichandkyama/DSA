package com.mylearning.java8;

import java.util.Arrays;
import java.util.List;

public class FindFirstElement {
    public static void main(String[] args){
        List<String> names = Arrays.asList("Vaishnavi", "Saichand", "Sriyaan", "Pooja");
        String name = names
                .stream()
                .filter(s -> s.startsWith("S"))
                .findFirst()
                .orElse(null);
        System.out.println("Finding first name starting with S is: "+name);
    }
}
