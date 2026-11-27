package Patterns;
import java.util.*;

/**
 * Advanced Pattern Printing Problems.
 * Covers:
 * - Hollow Rectangle
 * - Inverted & Rotated Half-Pyramid (two implementations)
 * - Inverted Half-Pyramid with Numbers
 * - Floyd's Triangle
 * - 0-1 Triangle
 * - Butterfly Pattern
 * - Solid Rhombus & Hollow Rhombus
 * - Diamond Pattern
 */
public class AdvancedPatterns {

    /**
     * Prints a hollow rectangle of stars with totRows rows and totCols columns.
     * Stars are printed only on the boundary (first/last row or first/last column).
     */
    public static void Hollow_Rectangle(int totRows , int totCols){
    //Outer loop - rows
    for(int i=1;i<=totRows;i++){
        //inner loop - cols
        for(int j = 1; j <= totCols ; j++){
            //check boundary condition
            if(i == 1 || i == totRows || j == 1 || j == totCols){
                //Boundary Cell
                System.out.print("*");
            }else{
                System.out.print(" ");
            }
        }
        System.out.println();
    }

}

    /**
     * Prints a right-aligned (rotated) half-pyramid of stars.
     * Row i has (space - i) leading spaces followed by i stars.
     */
    public static void rotated_PY(int line , int space , int star){
        for(int i = 1 ; i <= line ; i++){
            for(int j = space; j > i ; j--){
                System.out.print(" ");
            }
            for(int k = 1; k <= i ; k++){
                System.out.print("*");
            }
            System.out.println();
        }
    }

    /**
     * Prints an inverted & rotated half-pyramid of height n.
     * Row i has (n - i) spaces followed by i stars.
     */
    public static void inv_pyr(int n){
        //outer loop for no.of lines
        for(int i = 1 ; i <= n ; i++){
            //spaces
            for(int j = 1;j <= n-i ;j++){
                System.out.print(" ");
            }
            //stars
            for(int k = 1;k <= i ;k++){
                System.out.print("*");
            }
            System.out.println("");
        }
    }

    /**
     * Prints an inverted half-pyramid with numbers from 1 to (n - i + 1) on row i.
     */
    public static void inv_pyr_num(int n){
        //outer loop
        for(int i = 1;i <= n;i++){
            //numbers
            for(int j = 1; j <= n - i + 1 ; j++){
                System.out.print(j);
            }
            // for(int k = 0; k < i ; k++){
            //     System.out.print(" ");
            // }
            System.out.println();
        }
    }
    
    /**
     * Prints Floyd's Triangle of n rows using a continuously incrementing counter.
     */
    public static void floyd_tri(int n){
        //outer loop - no.of rows
        int count = 1;
        for(int i=1;i<=n;i++){
            //Numbers   
            for(int j = 1; j <= i ; j++){
                System.out.print(count+" ");
                count++;
            }
            System.out.println();
            
        }
    }

    /**
     * Prints a 0-1 Triangle of n rows.
     * Uses parity of (row + col): prints '1' when (i + j) is even, '0' when odd.
     */
    public static void tri_01(int n){
        //outer loop - rows
        for(int i=1;i<=n;i++){
            //inner loop - cols
            for(int j=1;j<=i;j++){
                if((i+j)%2==0){
                    System.out.print("1");
                }else{
                    System.out.print("0");
                }
            }
            System.out.println();
        }
    }

    /**
     * Prints a symmetric Butterfly pattern of size n (2n rows total).
     * Each row has: i stars + 2*(n - i) spaces + i stars.
     * Second half mirrors the first half by iterating i from n down to 1.
     */
    public static void butterfly(int n){
        //outer loop 
        for(int i=1;i<=n;i++){
            //star
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }
            //space
            for(int k=1;k<=2*(n-i);k++){
                System.out.print(" ");
            }
            //star
            for(int l=1;l<=i;l++){
                System.out.print("*");
            }
            System.out.println();
        }

        //second half

        //outer loop 
        for(int i=n;i>=1;i--){
            //star
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }
            //space
            for(int k=1;k<=2*(n-i);k++){
                System.out.print(" ");
            }
            //star
            for(int l=1;l<=i;l++){
                System.out.print("*");
            }
            System.out.println();
        }
    }

    /**
     * Prints a Solid Rhombus of size n.
     * Each row prints (n - i) leading spaces followed by n stars.
     */
    public static void rhombus(int n){
        //outer loop
        for(int i=1;i<=n;i++){
            //spaces
            for(int j=1;j<=n-i;j++){
                System.out.print(" ");
            }
            //star
            for(int k=1;k<=n;k++){
                System.out.print("*");
            }
            System.out.println();
        }
    }

    /**
     * Prints a Hollow Rhombus of size n.
     * Combines leading spaces with hollow rectangle boundary logic.
     */
    public static void hollow_rhombus(int n){
        //outer rows - outer loop
        for(int i=1;i<=n;i++){
            //spaces
            for(int j=1;j<n-i;j++){
                System.out.print(" ");
            }
            //star - boundary condition
            for(int j = 1;j<=n;j++){
            if(i==1 || i==n || j==n || j==1){
                System.out.print("*");
            }
            else{
                System.out.print(" ");
            }
            }
            System.out.println();
        }
    }

    /**
     * Prints a Diamond pattern of size n (2n rows total).
     * Row i prints (n - i) spaces followed by (2*i - 1) odd-numbered stars.
     * Second half mirrors the upper half from i = n down to 1.
     */
    public static void diamond(int n){
        //outer loop
        for(int i=1;i<=n;i++){
            //spaces
            for(int j=1;j<=n-i;j++){
                System.out.print(" ");
            }
            //star
            for(int k=1;k<=(2*i)-1;k++){
                System.out.print("*");
            }
            //spaces - no need for the spaces after the star
            // for(int j=1;j<=n-i;j++){
            //     System.out.print(" ");
            // }
            System.out.println();
        }
        //second half
        for(int i=n;i>=1;i--){
            //spaces
            for(int j=1;j<=n-i;j++){
                System.out.print(" ");
            }
            //star
            for(int k=1;k<=(2*i)-1;k++){
                System.out.print("*");
            }
            //spaces - no need for the spaces after the star
            // for(int j=1;j<=n-i;j++){
            //     System.out.print(" ");
            // }
            System.out.println();
        }
    }
    

    public static void main(String args[]){
        //Hollow_Rectangle(4,5);
        //rotated_PY(4,4,4);
        //inv_pyr(4);
        //inv_pyr_num(6);
        //floyd_tri(5);
        //tri_01(5);
        //butterfly(4);
        //rhombus(5);
        //hollow_rhombus(5);
        diamond(4);
    }
}
