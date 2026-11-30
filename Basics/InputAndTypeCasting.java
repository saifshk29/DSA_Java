package Basics;
import java.util.*;

/**
 * Scanner Input, Type Casting, Type Promotion, and Post-Increment.
 */
public class InputAndTypeCasting {
    public static void main(String args[]) {
        // --- 1. Taking String Input (Single Word vs Full Line) ---
        // Scanner sc = new Scanner(System.in);
        // System.out.println("Enter Your Name");
        // String input = sc.next(); // Reads a single word (stops at whitespace)
        // System.out.println(input);
        // System.out.println("Enter your full name , now can store string after space too");
        // String FullName = sc.nextLine(); // Reads the entire line including spaces
        // System.out.println(FullName);

        // --- 2. Type Casting (Narrowing Conversion: float -> int) ---
        // float a = 25.99f;
        // int b = (int)a; // Truncates decimal part; outputs 25
        // System.out.println(b);

        // --- 3. Type Promotion in Expressions ---
        // In Java, byte, short, and char are automatically promoted to int during arithmetic
        // byte a = 10;
        // short b = 15;
        // char c = 'c'; // ASCII value of 'c' is 99
        // System.out.println(a+b+c); // 10 + 15 + 99 = 124

        // Multiplying a byte by an int promotes the result to int, requiring explicit cast back to byte
        // byte a = 5;
        // a =(byte)(a*2);
        // System.out.println(a);

        // --- 4. Post-Increment Operator (a++) ---
        int a = 10;
        System.out.println(a);
        int b = a++; // Assigns current value of 'a' (10) to 'b', then increments 'a' to 11
        System.out.println(a);
        System.out.println(b);
    }
}
