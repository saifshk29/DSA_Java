package Basics;
import java.util.*;

/**
 * Loops, Loop Control Statements, Number Problems, and Basic Patterns.
 * Covers:
 * - Sum of first N natural numbers (while loop)
 * - Reversing a number (printing digits vs building reversed integer)
 * - Using break and continue with multiples of 10
 * - Checking if a number is Prime (optimized up to sqrt(n))
 * - Basic patterns: Square, Star Triangle, Inverted Star, Number Half-Pyramid, Character Triangle
 */
public class LoopsAndBasicPatterns {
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
        // }

        // --- 2. 4x4 Star Square Pattern ---
        // String str = "****";
        // for(int i=1;i<=4;i++){
        //     System.out.println(str);
        // }

        // --- 3. Right-Angled Star Triangle Pattern ---
        // for(int i = 1; i<=5; i++){
        //     System.out.println("");
        //     for(int j = 1;j<=i;j++){
        //         System.out.print("*");
        //     }
        // }

        // --- 4. Print Reverse of a Number ---
        // Scanner sc = new Scanner(System.in);
        // System.out.println("Enter the number you want to reverse");
        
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

        // --- 5. Loop Control: break on Multiple of 10 ---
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

        // --- 6. Loop Control: continue on Multiple of 10 ---
        // Skips printing if the entered number is a multiple of 10
        //   while(true){
        //     System.out.println("Enter the Number");
        // int n = sc.nextInt();
        //     if(n % 10 == 0){
        //         continue; // Jumps to next iteration
        //     }
        //     System.out.println("the number you entered is not a multiple of 10: " + n);
        // }

        // --- 7. Prime Number Check (Optimized O(sqrt(n))) ---
        // Any factor larger than sqrt(n) has a corresponding factor smaller than sqrt(n)
        // Scanner sc = new Scanner(System.in);
        // System.out.println("Enter the number you want to check if its Prime or not: ");
        // int n = sc.nextInt();
        // if(n == 1){
        //     System.out.println("The number is neither Prime nor composite");
        // }else{
        //     boolean isPrime = true;
        // for(int i = 2;i<=Math.sqrt(n);i++){
        //     if(n % i == 0){
        //         isPrime = false;
        //     }
        // }
        // if(isPrime == true){
        //     System.out.println("The number is Prime");
        // }else{
        //     System.out.println("The number is not Prime");
        // }
        // }

        // --- 8. Inverted Star Pattern ---
        // Stars per line decrease as line number increases: (n - line + 1)
        // int n=4;
        // for(int line = 1;line <= 4;line++){
        //     for(int star = 1;star <= (n-line+1);star++){
        //         System.out.print("*");
        //     }
        //     System.out.println("");
        // }

        // --- 9. Half-Pyramid Number Pattern ---
        // for(int i = 1;i<=4;i++){
        //     for(int n = 1;n<=i;n++){
        //         System.out.print(n);
        //     }
        //     System.out.println("");
        // }

        // --- 10. Continuous Character Pattern ---
        // Prints:
        // A
        // BC
        // DEF
        // GHIJ
        char ch = 'A'; // Starting character; increments continuously across rows
        for(int i = 1;i<=4;i++){
            // Inner loop prints 'i' characters on the i-th row
            for(int chars = 1;chars<=i;chars++){
                System.out.print(ch);
                ch++;
            }
            System.out.println("");
        }
    }

}
