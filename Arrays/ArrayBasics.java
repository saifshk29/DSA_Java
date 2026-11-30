package Arrays;
import java.util.*;

/**
 * Array Basics:
 * - Taking array input and computing percentage
 * - Pass by reference (arrays) vs Pass by value (primitives)
 */
public class ArrayBasics {

    /**
     * Demonstrates call by value (primitive 'a') vs call by reference (array 'marks').
     * Changes to 'a' stay local; changes to 'marks[i]' persist in the caller's array.
     */
    public static void update(int marks[],int a){
        a = 10;
        //update the values in the array
        for(int i=0;i<marks.length;i++){
            marks[i] += 1;
        }
    }

    public static void main(String args[]){
        // --- 1. Array Input & Percentage Calculation ---
        // int marks[] = new int[50];
        // Scanner sc = new Scanner(System.in);

        // marks[0] = sc.nextInt();
        // marks[1] = sc.nextInt();
        // marks[2] = sc.nextInt();

        // System.out.println("Marks of Phy: "+marks[0]);
        // System.out.println("Marks of Chem: "+marks[1]);
        // System.out.println("Marks of Maths: "+marks[2]);

        // int percentage = (marks[0] + marks[1] + marks[2])/3 ;
        
        // System.out.println("The percentage is: "+percentage+"%");

        // --- 2. Call by Value vs Call by Reference ---
        int marks[] = {97,98,99};
        int a = 5;
        update(marks,a);
        System.out.println("This was updated to 10 in the function, indicates call by value: "+a);
        //printing the array
        System.out.println("These values were updates in the function, indicates call by reference");
        for(int i=0;i<marks.length;i++){
            System.out.print(marks[i]+" ");
        }
    }
}
