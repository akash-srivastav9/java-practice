package com.imp.questions.string;


import java.util.*;

public class CharacterCount {

    public static void main(String[] args) {
         String str = "Akash Srivastav";

         Map<Character, Integer> map = new HashMap<>();

         for(char ch : str.toCharArray()){

             //Get current count (or 0 if not found) and add 1

             if (ch == ' ') {
                 continue;
             }

             map.put(ch, map.getOrDefault(ch, 0)+1);
         }

        System.out.println(map);
    }
}

