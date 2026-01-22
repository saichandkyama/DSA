package com.mylearning.java8;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class CountWords {
    public static void main(String[] args) {
        // words which has length > 3
        List<String> words = Arrays.asList("Sai","Sriyaan", "Pooja", "Ram");
        List<String> wordsCount = words.stream().filter(s->s.length()>3).collect(Collectors.toList());
        System.out.println("Words greater than 3 are: "+ wordsCount);

        //Count the words > 3
        // words which has length > 3
        long CountWords = words.stream().filter(s->s.length()>3).count();
        System.out.println("Words greater than 3 are: "+ CountWords);

    }
}
