package com.imp.questions.string;


public class LongestWord {

    public static void main(String[] args) {
        String str = "Java SpringBoot Microservices";

        String longest = "";

        for (String word : str.split("\\s+")) {
            if (word.length() > longest.length()) {
                longest = word;
            }
        }

        System.out.println(longest);
    }
}

