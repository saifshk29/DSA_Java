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

    /**
     * Prints each subarray along with its sum, and tracks the maximum and minimum subarray sums.
     * Time Complexity: O(n^3)
     */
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

    //Prefix Sub Arrays Maximum Sum O(n^2)
    public static void subarray_Prefix(int nums[]){
        //In this we calculate the sum of the elements from i to i - 1 
        //i = 1
        // prefix[i] = prefix[i-1] + nums[i];
        //start is the starting element of that sub array and end is the ending element
        //so the sum of any array would be prefix[end] - prefix[start-1] 
        int prefix[] = new int[nums.length];
        int max = Integer.MIN_VALUE;
        int sum = 0;
        prefix[0] = nums[0]; 
        //define the prefix array
        for(int i=1;i<prefix.length;i++){
            prefix[i] = prefix[i-1] + nums[i];
        }
        //now we define the start and the end element of the subarray
        for(int i=0;i<nums.length;i++){
            int start = i;
            //now we define the end element of the subarray
            for(int j=i;j<nums.length;j++){
                int end = j;
                sum = start == 0 ? prefix[end] : prefix[end] - prefix[start - 1];
                if(sum > max){
                    max = sum;
                }
            }
        }
        System.out.println("The maximum sum of any subarray is: "+max);
    }
    
    public static void maxKadanes(int nums[]){
        //we calculate the sum of the elements from i=0 to i<length
        //whenever the value of sum < 0 , then we make the sum = 0;
        int max = Integer.MIN_VALUE;
        int sum = 0;
        int count =0;
        boolean all_negative = false;
        //check if all the numbers in the array are -ve or not
        for(int i=0;i<nums.length;i++){
            if(nums[i] < 0){
                count++;
            }
            max = Math.max(nums[i],max);
        }
        if(count == nums.length){
            all_negative = true;
        }
        if(!all_negative){
            //calculating the sum
            for(int i=0;i<nums.length;i++){
                sum += nums[i];
                if(sum < 0){
                    sum = 0;
                }
                max = Math.max(sum,max);
            }
            System.out.println("The maximum sum of the subarray is: "+max);
        }else{
            System.out.println("The maximum sum of the subarray is: "+max);
        }
        
    }

    public static void main(String args[]){
        int nums[] = {2,4,6,8,10};
        int nums1[] = {-2,-3,4,-1,-2,1,5,-3};
        // revArray(nums);
        // pairs(nums);
        // subArrays(nums);
        // subArray_1(nums);
        subarray_Prefix(nums);
        maxKadanes(nums1);
    }
}
