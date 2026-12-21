package com.imp.questions.number;


public class ReverseNumber {

    public static int reverse(int n) {

        int result = 0;

        while (n != 0) {

            int digit = n % 10;

            result = result * 10 + digit;

            n /= 10;
        }

        return result;
    }

    public static void main(String[] args) {
        System.out.println(reverse(12345));
    }
}

