package Functions;
import java.util.*;

/**
 * Functions (Methods), Factorial, Binomial Coefficient, and Prime Numbers.
 * Covers:
 * - Basic sum function
 * - Factorial calculation (used for Binomial Coefficient nCr)
 * - Optimized Prime check using sqrt(n)
 * - Printing all Prime numbers in a range [2, n]
 */
public class FunctionsAndPrimes {
    // Helper method to return the sum of two integers
    // public static int calculateSum(int a,int b){
    //     return a + b;
        
    // }

    /**
     * Computes the factorial of a non-negative integer n (n!).
     * Time Complexity: O(n), Space Complexity: O(1)
     */
    public static int factorial(int n){
        int j = 1;
        // Multiply j by each integer from 2 up to n
        for(int i = 1;i<n;i++){
            j = j * (i+1);
        }
        return j;
    }

    /**
     * Checks whether a given integer n is prime.
     * Optimized to check divisors only up to Math.sqrt(n).
     * Time Complexity: O(sqrt(n)), Space Complexity: O(1)
     */
    public static boolean isPrime(int n){
        // boolean isPrime = false;
        // 2 is the smallest and only even prime number
        if(n==2){
            return true;
        }
        // If n has any divisor other than 1 and itself, at least one lies <= sqrt(n)
        for(int i = 2;i<=Math.sqrt(n);i++){
            if(n%i==0){
                // isPrime = false;
                return false;
            }
        }
        // return isPrime;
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

        // --- 1. Sum of Two Numbers ---
        // System.out.println("Enter The First Number:");
        // int a = sc.nextInt();
        // System.out.println("Enter The Second Number:");
        // int b = sc.nextInt();
        // int sum = calculateSum(a,b);
        // System.out.println("The sum of the two input parameters is: "+sum);

        // --- 2. Factorial of N ---
        // System.out.println("Enter the number you want to find the factorial for:");
        // int n = sc.nextInt();
        // int factorial = factorial(n);
        // System.out.println("The factorial for " + n + " is : "+factorial);

        // --- 3. Binomial Coefficient: nCr = n! / (r! * (n - r)!) ---
        // System.out.println("Enter the value of N:");
        // int n = sc.nextInt();
        // System.out.println("Enter the value of R:");
        // int r = sc.nextInt();
        // int fact_n = factorial(n);
        // int fact_r = factorial(r);
        // int fact_n_r = factorial((n-r));
        // System.out.println("The factorial of N is : "+fact_n+"\nThe factorial of R is : "+fact_r+"\nThe factorial of (N-R) is : "+fact_n_r);
        // int coeff = (fact_n) / (fact_r * fact_n_r);
        // System.out.println("The Binomial Coeff of N: "+n+" and R: "+r+" is: "+coeff);

        // --- 4. Single Prime Check ---
        // System.out.println("Enter The number you want to check:");
        // int n = sc.nextInt();
        // System.out.println(isPrime(n));

        // --- 5. Primes in Range [2, n] ---
        System.out.println("Enter the range , for all the prime numbers in that range:");
        int n = sc.nextInt();
        PrimesinRange(n);
    }

}
