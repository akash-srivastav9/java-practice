package com.imp.questions.streamApi;

import java.util.*;
import java.util.stream.*;

public class WordFrequency {

    public static void main(String[] args) {

        String str =
                "java spring java microservices spring java";

        Map<String, Long> result =
                Arrays.stream(str.split("\\s+"))
                        .collect(Collectors.groupingBy(
                                word -> word,
                                LinkedHashMap::new,
                                Collectors.counting()
                        ));

        System.out.println(result);
    }
}

