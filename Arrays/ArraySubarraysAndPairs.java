package Arrays;

/**
 * Array Manipulation, Pairs, and Subarrays:
 * - Reversing an array in-place (two-pointer technique)
 * - Printing all unique pairs in an array
 * - Printing all contiguous subarrays
 */
public class ArraySubarraysAndPairs {

    /**
     * Reverses the array in-place using the two-pointer approach, then prints it.
     * Swaps elements at 'start' and 'end' while moving them toward the center.
     * Time Complexity: O(n), Space Complexity: O(1)
     */
    public static void revArray(int nums[]){
        //define start end
        int start = 0 ;
        int end = nums.length-1;
        int temp = 0;
        while(start<end){
            temp = nums[start];
            nums[start] = nums[end];
            nums[end] = temp;
            start++;
            end--;
        }
        for(int i = 0 ; i<nums.length;i++){
            System.out.print(nums[i]+" ");
        }
    }

    /**
     * Prints all unique pairs (nums[i], nums[j]) where i < j, and counts total pairs.
     * Total pairs = n * (n - 1) / 2.
     * Time Complexity: O(n^2), Space Complexity: O(1)
     */
    public static void pairs(int nums[]){
        int tot_pairs = 0;
        for(int i=0;i<nums.length;i++){
            int curr = nums[i];
            for(int j=i+1;j<nums.length;j++){
                //Print Pairs
                System.out.print("("+curr+","+nums[j]+")");
                tot_pairs++;
            }
            System.out.println();
        }
        System.out.print("The total pairs are :"+tot_pairs);
    }

    /**
     * Prints all contiguous subarrays of 'nums' and counts the total number of subarrays.
     * Total subarrays = n * (n + 1) / 2.
     * Time Complexity: O(n^3) due to three nested loops (start, end, and printing).
     */
    public static void subArrays(int nums[]){
        int tot_SA=0;
        //define the start element
        for(int i=0;i<nums.length;i++){
            //define the end element
            int start = i;
            for(int j=i;j<nums.length;j++){
                int end = j;
                for(int k=start;k<=end;k++){
                    //Print everything between start and end
                    System.out.print(nums[k]+" ");
                }
                System.out.print(",");
                tot_SA++;
            }
            System.out.println();
        }
        System.out.print("The total sub arrays are :"+tot_SA);
    }

    public static void main(String args[]){
        int nums[] = {2,4,6,8,10};
        // revArray(nums);
        //pairs(nums);
        subArrays(nums);
    }
}
