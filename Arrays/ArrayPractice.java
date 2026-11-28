package Arrays;



public class ArrayPractice {
    public static int Cards(int nums[] , int t, int r){
        int max = Integer.MIN_VALUE;
        for(int i = t;i>=0 && (t-i) <= r;i--){
            int sum =0;
            // System.out.print("Left: "+i);
            // System.out.println("Right: "+(t-i));
            for(int j=0;j<i;j++){
                sum += nums[j];
            }
            for(int k = nums.length - 1;k>= nums.length - (t-i);k--)
            {
                sum+=nums[k];
            }
            if(sum>max){
                max = sum;
            } 
        }
            return max;
    }
    public static void main(String args[]){
        int nums[] = {1,2,3,4,5};
        int t = 3;
        int r= 1;
        System.out.println("The max possible sum is: "+Cards(nums, t, r));
        //Cards(nums, t, r);
    }
}
