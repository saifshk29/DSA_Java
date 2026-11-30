package Patterns;

/**
 * Hollow & Rhombus Patterns:
 * - Hollow Rectangle
 * - Solid Rhombus
 * - Hollow Rhombus
 */
public class HollowAndRhombusPatterns {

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

    public static void main(String args[]){
        //Hollow_Rectangle(4,5);
        //rhombus(5);
        hollow_rhombus(5);
    }
}
