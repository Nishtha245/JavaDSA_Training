package FlowControl.Conditioning.Iterables;

import java.util.Scanner;

public class PrimeNumber {

    
    public static boolean isPrime(int n) {
        if (n <= 1) {
            return false; // 0 and 1 are not prime
        }

        for (int i = 2; i <= Math.sqrt(n); i++) { 
            if (n % i == 0) {
                return false; 
            }
        }

        return true; 
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number:");
        int n = sc.nextInt();

        boolean result = isPrime(n);

        if (result) {
            System.out.println(n + " is a prime number");
        } else {
            System.out.println(n + " is not a prime number");
        }

        sc.close();
    }
}
