package coding;

public class FindMissingNumberInArray {
    public static void main(String[] args) {
        int[] arr = {1,2,4,5};
        int n = 5;

        long expected = (long) n*(n+1)/2;
        long actual = 0;

        for(int num : arr){
            actual += num;
        }
        System.out.println(expected - actual);
    }

}
