package Patterns;

/**
 * Pyramid & Triangle Patterns:
 * - Rotated Half-Pyramid (two approaches)
 * - Inverted Half-Pyramid with Numbers
 * - Floyd's Triangle
 * - 0-1 Triangle
 */
public class PyramidPatterns {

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

    public static void main(String args[]){
        //rotated_PY(4,4,4);
        //inv_pyr(4);
        //inv_pyr_num(6);
        //floyd_tri(5);
        tri_01(5);
    }
}
