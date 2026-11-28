package Arrays;
import java.util.*;

/**
 * Core Array Operations and Algorithms.
 * Covers:
 * - Pass by reference (arrays) vs Pass by value (primitives)
 * - Linear Search
 * - Finding Largest and Smallest elements
 * - Binary Search (on sorted arrays)
 * - Reversing an array in-place (two-pointer technique)
 * - Printing all unique pairs in an array
 * - Printing all contiguous subarrays
 */
public class ArrayOperations {
    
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

    /**
     * Searches for 'key' sequentially from index 0 to n-1.
     * Returns the index if found, otherwise -1.
     * Time Complexity: O(n), Space Complexity: O(1)
     */
    public static int linearSearch(int numbers[] , int key){
        for(int i=0;i<numbers.length;i++){
            if(numbers[i]==key){
                return i;
            }
        }
        return -1;
    }

    /**
     * Finds and prints the smallest element, and returns the largest element in 'nums'.
     * Initializes largest to -infinity (MIN_VALUE) and smallest to +infinity (MAX_VALUE).
     * Time Complexity: O(n), Space Complexity: O(1)
     */
    public static int getLargest(int nums[]){
        int largest = Integer.MIN_VALUE;
        int smallest = Integer.MAX_VALUE;
        for(int i=0;i<nums.length;i++){
            if(largest < nums[i]){
                largest = nums[i];
            }
            if(smallest > nums[i]){
                smallest = nums[i];
            }
        }
        System.out.println("The smallest number is : " + smallest);
        return largest;
    }

    /**
     * Searches for 'key' in a SORTED array using Binary Search.
     * Repeatedly halves the search space [start, end] by comparing nums[mid] with key.
     * Time Complexity: O(log n), Space Complexity: O(1)
     */
    public static int binarySearch(int nums[],int key){
        //define start and end
        int start = 0;
        int end = nums.length - 1;
        //start while loop , where the start should be less than or equal to end , cant be bigger than end
        while(start<=end){
            //define the mid
            int mid = (start+end)/2;
            if(nums[mid]==key){
                return mid;
            }
            //check others
            if(nums[mid]<key){
                //the second half
                //update the start
                start = mid + 1;
            }else{
                //when the key in smaller than the mid value
                //update the end
                end = mid - 1;
            }
        }
        return -1;
    }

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

    //Print the sum of each sub array & find the max n min in those sums
    public static void subArray_1(int nums[]){
        int max = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;
        //first loop to define start
        for(int i=0;i<nums.length;i++){
            int first = i;
            //second loop to define the end -> which will go from that number till the end of the array
            for(int j=i;j<nums.length;j++){
                //define the last element
                int sum = 0;
                int last = j;
                //Now we have the first and the last element for the subarray -> now we run another loop to print those
                System.out.print("[");
                for(int k=first;k<=last;k++){
                    System.out.print(nums[k]+" ");
                    sum += nums[k];
                }
                    if(sum>max){
                        max = sum;
                    }
                    if(sum<min){
                        min = sum;
                    }
                    System.out.print("]");
                    System.out.println("Sum of sub array :"+sum);
                    

            }
            System.out.println();
        }
        System.out.println("The max sum of sub arrays is :"+max);
        System.out.println("The min sum of sub arrays is :"+min);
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
        // int marks[] = {97,98,99};
        // int a = 5;
        // update(marks,a);
        // System.out.println("This was updated to 10 in the function, indicates call by value: "+a);
        // //printing the array
        // System.out.println("These values were updates in the function, indicates call by reference");
        // for(int i=0;i<marks.length;i++){
        //     System.out.print(marks[i]+" ");
        // }

        // --- 3. Linear Search ---
        // int numbers[] = {2,4,6,8,10,12,14,16};
        // int key = 10;
        // int index = linearSearch(numbers, key);
        // if(index==-1){
        //     System.out.println("The key was not found");
        // }else{
        //     System.out.println("The key is at index:"+index);
        // }

        // --- 4. Largest & Smallest in Array ---
        // int nums[] = {1,2,6,3,5};
        // System.out.println("The largest number is : "+getLargest(nums));

        // --- 5. Binary Search ---
        // int nums[] = {2,4,6,8,10,12};
        // int key = 4;
        // int index = binarySearch(nums, key);
        // if(index == -1){
        //     System.out.println("The key isnt present in the array");
        // }else{
        //     System.out.println("The key is present at : " + index);
        // }

        // --- 6. Reverse Array, Pairs, and Subarrays ---
        int nums[] = {2,4,6,8,10};
        // revArray(nums);
        //pairs(nums);
        // subArrays(nums);
        subArray_1(nums);

    }
}
