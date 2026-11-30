package Basics;
import java.util.*;

/**
 * Conditional Statements: Income Tax Calculator (if-else) and Simple Calculator (switch).
 */
public class ConditionalsAndCalculator {
    public static void main(String args[]) {
        // --- 1. Income Tax Calculator (if - else if - else) ---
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

        // --- 2. Simple Calculator using Switch Statement ---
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
