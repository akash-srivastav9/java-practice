//1. Reverse a String without using reverse()
//Input: "Hello Java" , //Output: "avaJ olleH"

package com.imp.questions.string;



    public class ReverseString {
        public static void main(String[] args) {
//            String original = "Coding";
            String original = "Hello Java";
            StringBuilder reversed = new StringBuilder();

            for (int i = original.length() - 1; i >= 0; i--) {
                reversed.append(original.charAt(i));
            }

            System.out.println(reversed.toString()); // Output: gnidoC
        }
    }



//Complexity:
//
//Time: O(n)
//
//Space: O(n) for the character array.


