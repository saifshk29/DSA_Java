package Functions;
import java.util.*;

/**
 * Math Functions: Sum, Factorial, and Binomial Coefficient (nCr).
 */
public class MathFunctions {
    // Helper method to return the sum of two integers
    public static int calculateSum(int a,int b){
        return a + b;
    }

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
        System.out.println("Enter the value of N:");
        int n = sc.nextInt();
        System.out.println("Enter the value of R:");
        int r = sc.nextInt();
        int fact_n = factorial(n);
        int fact_r = factorial(r);
        int fact_n_r = factorial((n-r));
        System.out.println("The factorial of N is : "+fact_n+"\nThe factorial of R is : "+fact_r+"\nThe factorial of (N-R) is : "+fact_n_r);
        int coeff = (fact_n) / (fact_r * fact_n_r);
        System.out.println("The Binomial Coeff of N: "+n+" and R: "+r+" is: "+coeff);
    }
}
