package Arrays;

/**
 * Array Searching & Min/Max:
 * - Linear Search
 * - Finding Largest and Smallest elements
 * - Binary Search (on sorted arrays)
 */
public class ArraySearching {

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

    public static void main(String args[]){
        // --- 1. Linear Search ---
        // int numbers[] = {2,4,6,8,10,12,14,16};
        // int key = 10;
        // int index = linearSearch(numbers, key);
        // if(index==-1){
        //     System.out.println("The key was not found");
        // }else{
        //     System.out.println("The key is at index:"+index);
        // }

        // --- 2. Largest & Smallest in Array ---
        // int nums[] = {1,2,6,3,5};
        // System.out.println("The largest number is : "+getLargest(nums));

        // --- 3. Binary Search ---
        int nums[] = {2,4,6,8,10,12};
        int key = 4;
        int index = binarySearch(nums, key);
        if(index == -1){
            System.out.println("The key isnt present in the array");
        }else{
            System.out.println("The key is present at : " + index);
        }
    }
}
