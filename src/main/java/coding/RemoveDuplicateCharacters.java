package coding;

import java.util.LinkedHashSet;
import java.util.Set;

public class RemoveDuplicateCharacters {
    public static void main(String[] args) {
         String s = "programming";

         Set<Character> set = new LinkedHashSet<>();

         for(char c : s.toCharArray()){
             set.add(c);
         }

         StringBuilder result = new StringBuilder();

         for(char c : set){
             result.append(c);
         }

        System.out.println(result);
    }
}
