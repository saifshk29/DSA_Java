package Patterns;

/**
 * Basic Nested-Loop Patterns:
 * - 4x4 Star Square
 * - Right-Angled Star Triangle
 * - Inverted Star Triangle
 * - Half-Pyramid Number Pattern
 * - Continuous Character Pattern (A / BC / DEF / GHIJ)
 */
public class BasicPatterns {
    public static void main(String args[]) {
        // --- 1. 4x4 Star Square Pattern ---
        // String str = "****";
        // for(int i=1;i<=4;i++){
        //     System.out.println(str);
        // }

        // --- 2. Right-Angled Star Triangle Pattern ---
        // for(int i = 1; i<=5; i++){
        //     System.out.println("");
        //     for(int j = 1;j<=i;j++){
        //         System.out.print("*");
        //     }
        // }

        // --- 3. Inverted Star Pattern ---
        // Stars per line decrease as line number increases: (n - line + 1)
        // int n=4;
        // for(int line = 1;line <= 4;line++){
        //     for(int star = 1;star <= (n-line+1);star++){
        //         System.out.print("*");
        //     }
        //     System.out.println("");
        // }

        // --- 4. Half-Pyramid Number Pattern ---
        // for(int i = 1;i<=4;i++){
        //     for(int n = 1;n<=i;n++){
        //         System.out.print(n);
        //     }
        //     System.out.println("");
        // }

        // --- 5. Continuous Character Pattern ---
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
