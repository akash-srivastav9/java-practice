package com.imp.questions.string;

import java.util.Arrays;

public class CheckAnagram {

    public static boolean isAnagram(String s1, String s2){

        //Step:1 Remove white space and convert to lower case

        s1 = s1.replaceAll("\\s", "").toLowerCase();
        s2 = s2.replaceAll("\\s", "").toLowerCase();

        //Step:2 If length differ that can not be Anagram

        if(s1.length()!= s2.length()){
            return false;
        }

        //Step:3 Convert to char array and sort them

        char[] arr1 = s1.toCharArray();
        char[] arr2 = s2.toCharArray();

        Arrays.sort(arr1);
        Arrays.sort(arr2);

        //Step:4 Compared sorted array

        return  Arrays.equals(arr1, arr2);
    }

    public static void main(String[] args) {
        String s1 = "listen";
        String s2 = "silent";

        if(isAnagram(s1, s2)){
            System.out.println(s1 + " and " + s2 + " are anagram ");
        }else {
            System.out.println(s1 + " and " + s2 + " are not anagram ");
        }
    }
}
