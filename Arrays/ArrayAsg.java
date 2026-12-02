package Arrays;

public class ArrayAsg {

    //Q1 check if an element repeats if yes return true else return false
    public static boolean Repeats(int nums[]){
        //we will run two loops to check the i with the j=i+1 until j<nums.len
        //first loop for i
        for(int i=0;i<nums.length;i++){
            for(int j=i+1;j<nums.length;j++){
                if(nums[i]==nums[j]){
                    return true;
                }
            }
        }
        return false;
    }

    //Q2 Array pivoted find the target TC = O(log n)
    //for this first we need to find the index of the smallest number in the array
    //After this we wil have two sorted arrays , then we compare the smallest number with the target and get to know which array to check
    //To find the smallest elements index
    public static int smallest_el_index(int nums[]){
        //we find it using binary search
        int start = 0;
        int end = nums.length - 1;
        while(start<end){
            //find the mid
            int mid = start + (end-start)/2;
            //check if the mid is the smallest number or not 
            //in an asc ordered array , the previous number (i-1) is always smaller than i,if thts not the case we know the i is the smallest
            //cause on the right it will have the greater elements cause its an asc sorted array
            if( mid > 0 && nums[mid - 1] > nums[mid]){
                return mid;
            }
            //check if the smallest element lies on the right of the mid
            else if(nums[mid] >= nums[start] && nums[mid] > nums[end]){
                start = mid + 1;
            }else{
                end = mid -1;
            }

        }

        return start;
    }

    //Now the binary search
    public static int target_search(int nums[],int start,int end,int target){
        while(start<=end){
            int mid= start +(end -start)/2;
            if(nums[mid]==target){
                return mid;
            }
            else if(target > nums[mid]){
                start = mid +1;
            }else{
                end = mid-1;
            }
        }
        return -1;
    }

    public static void main(String args[]){
        int nums[] = {1,2,3,1};
        //System.out.println(Repeats(nums));
        int nums1[] = {4,5,6,7,0,1,2};
        int target = 2;
        int smallest_index = smallest_el_index(nums1);
        System.out.println(smallest_index);
        //check which array to look at the left of the mid or the right of the mid
        //check if the target lies between the smallest element and the last element
        if(target >= nums1[smallest_index] && target <= nums1[nums1.length-1]){
            int start = smallest_index;
            int end = nums1.length-1;
            int target_index =  target_search(nums1,start,end,target);
            System.out.println("The index of the target element is: "+target_index);
        }else{
            int start = 0;
            int end = smallest_index-1;
            int target_index =  target_search(nums1,start,end,target);
            System.out.println("The index of the target element is: "+target_index);
        }
    }
}
