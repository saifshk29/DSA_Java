package Patterns;

/**
 * Symmetric Two-Half Patterns:
 * - Butterfly Pattern
 * - Diamond Pattern
 */
public class ButterflyAndDiamondPatterns {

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
        //butterfly(4);
        diamond(4);
    }
}
