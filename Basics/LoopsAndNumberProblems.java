package Basics;
import java.util.*;

/**
 * Loops, Loop Control Statements (break/continue), and Number Problems.
 * Covers: Sum of N natural numbers, Reverse of a number, Multiples of 10, Prime check.
 */
public class LoopsAndNumberProblems {
    public static void main(String args[]) {
        // --- 1. Sum of First N Natural Numbers ---
        // Scanner sc = new Scanner(System.in);
        // System.out.println("Enter the n");
        // int n = sc.nextInt();
        // int sum = 0;
        // int i = 1;
        // while(i<=n){
        //     sum += i;
        //     i++;
        // }
        // System.out.println(sum);

        // --- 2. Print Reverse of a Number ---
        // Scanner sc = new Scanner(System.in);
        // System.out.println("Enter the number you want to reverse");
        // int n = sc.nextInt();
        
        // Approach A: Extract and print last digit one by one using modulo (%) and division (/)
        // int last_digit;
        // while(n>0){
        //     last_digit = n % 10;
        //     System.out.print(last_digit);
        //     n /= 10;
        // }

        // Approach B: Store the reversed number in a variable (rev_num = rev_num * 10 + last_digit)
        // int rev_num = 0;
        // while(n>0){
        //     last_digit = n % 10;
        //     rev_num = (rev_num*10) + last_digit;
        //     n /= 10;
        // }
        // System.out.println(rev_num);

        // --- 3. Loop Control: break on Multiple of 10 ---
        // Keeps taking input until the user enters a multiple of 10
        // while(true){
        //     System.out.println("Enter the Number");
        // int n = sc.nextInt();
        //     if(n % 10 == 0){
        //         System.out.println(n +" Is a Multiple of 10");
        //         break; // Exits the infinite loop
        //     }
        //     System.out.println("the number you entered is not a multiple of 10: " + n);
        // }

        // --- 4. Loop Control: continue on Multiple of 10 ---
        // Skips printing if the entered number is a multiple of 10
        //   while(true){
        //     System.out.println("Enter the Number");
        // int n = sc.nextInt();
        //     if(n % 10 == 0){
        //         continue; // Jumps to next iteration
        //     }
        //     System.out.println("the number you entered is not a multiple of 10: " + n);
        // }

        // --- 5. Prime Number Check (Optimized O(sqrt(n))) ---
        // Any factor larger than sqrt(n) has a corresponding factor smaller than sqrt(n)
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number you want to check if its Prime or not: ");
        int n = sc.nextInt();
        if(n == 1){
            System.out.println("The number is neither Prime nor composite");
        }else{
            boolean isPrime = true;
        for(int i = 2;i<=Math.sqrt(n);i++){
            if(n % i == 0){
                isPrime = false;
            }
        }
        if(isPrime == true){
            System.out.println("The number is Prime");
        }else{
            System.out.println("The number is not Prime");
        }
        }
    }
}
