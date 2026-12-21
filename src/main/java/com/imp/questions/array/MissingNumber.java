package com.imp.questions.array;


public class MissingNumber {

    public static void main(String[] args) {

        int[] arr = {1, 2, 4, 5, 6};
        int n = 6;

        long expected = (long) n * (n + 1) / 2;
        long actual = 0;

        for (int num : arr) {
            actual += num;
        }

        System.out.println(expected - actual);
    }
}
