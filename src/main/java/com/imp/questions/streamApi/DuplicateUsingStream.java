package com.imp.questions.streamApi;


import java.util.*;
import java.util.stream.*;

public class DuplicateUsingStream {

    public static void main(String[] args) {

        List<Integer> list = Arrays.asList(
                1, 2, 3, 2, 4, 1, 5
        );

        Set<Integer> seen = new HashSet<>();

        Set<Integer> duplicates = list.stream()
                .filter(n -> !seen.add(n))
                .collect(Collectors.toCollection(
                        LinkedHashSet::new
                ));

        System.out.println(duplicates);
    }
}
