package Functions;
import java.util.*;

/**
 * Number System Conversions (Binary <-> Decimal).
 * Covers:
 * - Binary to Decimal conversion using powers of 2
 * - Decimal to Binary conversion using repeated division by 2 and powers of 10
 */
public class NumberSystemConversion {

    /**
     * Converts a binary number (represented as an integer of 0s and 1s) to decimal.
     * Approach: Extract each digit from right to left (% 10), multiply by 2^pow, and sum.
     * Time Complexity: O(d) where d is the number of binary digits.
     */
    public static void binToDec(int binNum){
        int num = binNum; // Preserve original input for display
        int pow = 0;
        int decNum = 0;
        while(binNum > 0){
            int lastDigit = binNum % 10;
            // Multiply current bit by 2^pow and accumulate into decNum
            decNum = decNum + (lastDigit * (int)Math.pow(2, pow));
            pow++;
            binNum /= 10; // Remove the processed rightmost digit
        }
        System.out.println("The Decimal Number for "+ num +" is : "+decNum);
    }

    /**
     * Converts a decimal integer to its binary representation (stored as an integer).
     * Approach: Repeatedly divide by 2, take remainders, and place them at 10^pow.
     * Time Complexity: O(log2(n))
     */
    public static void decToBin(int decNum){
        int num = decNum; // Preserve original input for display
        int rem = 0;
        int binNum = 0;
        int pow = 0;
        while(decNum > 0){
            rem = decNum % 2; // Remainder gives the next binary bit (LSB to MSB)
            // Place the bit at the appropriate decimal position (10^pow)
            binNum = binNum + (rem * (int)Math.pow(10,pow));
            pow++;
            decNum /= 2;
        }
        System.out.println("The Binary Number for " + num +" is : "+binNum);
    }
   
    public static void main(String args[]){               
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Number you want to convert from Binary to Decimal:");
        int binNum = sc.nextInt();
        binToDec(binNum);
        System.out.println("Enter the Number you want to convert from Decimal to Binary:"); 
        int decNum = sc.nextInt();
        decToBin(decNum);
    }
}
