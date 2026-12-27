package coding;

public class ReverseStringWithoutUsingReverse {

    public static void main(String[] args) {

        String Original = "Akash Srivastav";
        StringBuilder reversed = new StringBuilder();

         for(int i = Original.length()-1; i>=0; i--){
             reversed.append(Original.charAt(i));
         }

        System.out.println(reversed.toString());
    }
}
