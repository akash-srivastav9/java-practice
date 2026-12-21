package com.imp.questions.number;


public class ArmstrongNumber {

    public static boolean isArmstrong(int n) {

        if (n < 0) return false;

        int original = n;
        int digits = String.valueOf(n).length();

        int sum = 0;

        while (n > 0) {

            int digit = n % 10;

            sum += (int) Math.pow(digit, digits);

            n /= 10;
        }

        return sum == original;
    }

    public static void main(String[] args) {
        System.out.println(isArmstrong(153));
    }
}

