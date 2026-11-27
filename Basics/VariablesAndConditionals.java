package Basics;
import java.util.*;

/**
 * Variables, Data Types, Type Casting, Operators, and Conditional Statements.
 * Covers:
 * - Taking input with Scanner (next, nextLine)
 * - Type casting and type promotion rules in Java
 * - Post-increment operator
 * - Income tax calculation using if-else-if
 * - Basic arithmetic calculator using switch-case
 */
public class VariablesAndConditionals {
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
        // int a = 10;
        // System.out.println(a);
        // int b = a++; // Assigns current value of 'a' (10) to 'b', then increments 'a' to 11
        // System.out.println(a);
        // System.out.println(b);
        
        // --- 5. Income Tax Calculator (if - else if - else) ---
        // Scanner Sc = new Scanner(System.in);
        // System.out.println("Enter Your Income");
        // int income = Sc.nextInt();
        // int tax;
        // if(income < 500000){
        //     tax = 0; // 0% tax below 5L
        //     System.out.println("The total Tax is " + tax);
        // }
        // else if(income >= 500000 && income < 100000){
        //     tax =(int)(income * 0.2); // 20% tax slab
        //     System.out.println("The total Tax is " + tax);
        // }
        // else{
        //     tax = (int)(income * 0.3); // 30% tax slab
        //     System.out.println("The total Tax is " + tax);
        // }

        // --- 6. Simple Calculator using Switch Statement ---
        Scanner sc = new Scanner(System.in);
        System.out.println("CALCULATOR");
        System.out.println("Enter Num1");
        int num1 = sc.nextInt();
        System.out.println("Enter Num2");
        int num2 = sc.nextInt();
        System.out.println("Enter Operator");
        // Read the first character of the input token as the operator (+, -, *, /, %)
        char operator = sc.next().charAt(0);
        System.out.println("The Answer is");

        // Match the operator and perform the corresponding arithmetic operation
        switch(operator){
            case '+' : System.out.println(num1 + num2);
                       break;
            case '-' : System.out.println(num1-num2);
                        break;
            case '*' : System.out.println(num1*num2);
                        break;
            case '/' : System.out.println(num1/num2);
                        break;
            case '%' : System.out.println(num1%num2);
                        break;
        }
    }
}
