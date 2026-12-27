package com.imp.questions.array;
import java.util.*;

public class DuplicateArray {
    public static void main(String[] args) {
        int[] numbers = {1, 2, 3, 2, 4, 5, 1, 1};

        Set<Integer> seen = new HashSet<>();
        Set<Integer> duplicates = new HashSet<>(); // Prevents printing the same duplicate multiple times

        for (int num : numbers) {
            if (!seen.add(num)) {
                duplicates.add(num);
            }
        }

        System.out.println("Duplicates: " + duplicates); // Output: Duplicates: [1, 2]
    }
}



