package coding;

import java.util.HashSet;
import java.util.Set;

public class FindDuplicateElementInArray {

    public static void main(String[] args) {

        int[] numbers = {1,2,3,2,4,5,1,1};

        Set<Integer> seen  = new HashSet<>();
        Set<Integer> duplicate = new HashSet<>();

        for(int num : numbers){
            if(!seen.add(num)){
                duplicate.add(num);
            }
        }
        System.out.println("Duplicate Number : "+ duplicate);
    }
}
