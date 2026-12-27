package coding;

public class CheckPrimeNumber {


    public static boolean isPrime(int num) {

        if (num <= 1) {
            return false;
        }

        for (int i = 2; i < num; i++) {
            if (num % i == 0) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {

        int num = 17;

        if (isPrime(num)) {
            System.out.println(num + " is Prime Number");
        } else {
            System.out.println(num + " is not a Prime Number");
        }
    }
}


