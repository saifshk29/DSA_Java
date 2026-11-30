package Functions;
import java.util.*;

/**
 * Prime Number Functions: Single Prime Check and Primes in Range [2, n].
 */
public class PrimeFunctions {
    /**
     * Checks whether a given integer n is prime.
     * Optimized to check divisors only up to Math.sqrt(n).
     * Time Complexity: O(sqrt(n)), Space Complexity: O(1)
     */
    public static boolean isPrime(int n){
        // 2 is the smallest and only even prime number
        if(n==2){
            return true;
        }
        // If n has any divisor other than 1 and itself, at least one lies <= sqrt(n)
        for(int i = 2;i<=Math.sqrt(n);i++){
            if(n%i==0){
                return false;
            }
        }
        return true;
    }

    /**
     * Prints all prime numbers from 2 up to n (inclusive).
     * Time Complexity: O(n * sqrt(n))
     */
    public static void PrimesinRange(int n){
        for(int i = 2;i<=n;i++){
            if(isPrime(i)){
                System.out.println(i);
            }
        }
    }

    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);

        // --- 1. Single Prime Check ---
        // System.out.println("Enter The number you want to check:");
        // int n = sc.nextInt();
        // System.out.println(isPrime(n));

        // --- 2. Primes in Range [2, n] ---
        System.out.println("Enter the range , for all the prime numbers in that range:");
        int n = sc.nextInt();
        PrimesinRange(n);
    }
}
