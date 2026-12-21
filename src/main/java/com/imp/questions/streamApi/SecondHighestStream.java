package com.imp.questions.streamApi;


import java.util.*;
import java.util.stream.*;

public class SecondHighestStream {

    public static void main(String[] args) {

        List<Integer> list = Arrays.asList(
                10, 20, 30, 40, 50, 50
        );

        Optional<Integer> result = list.stream()
                .distinct()
                .sorted(Comparator.reverseOrder())
                .skip(1)
                .findFirst();

        System.out.println(result.orElse(null));
    }
}

