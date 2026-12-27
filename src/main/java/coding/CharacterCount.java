package coding;

import java.util.HashMap;
import java.util.Map;

public class CharacterCount {
    public static void main(String[] args) {
//        String s = "banana";
        String s = "Akash Srivastav";

        Map<Character, Integer> map = new HashMap<>();

        for(char c : s.toCharArray()){

            if(c == ' '){
                continue;
            }
            map.put(c, map.getOrDefault(c, 0)+1);
        }

        System.out.println(map);
    }
}
