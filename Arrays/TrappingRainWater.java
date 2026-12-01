package Arrays;

public class TrappingRainWater {

    public static int trappedWater(int height[] , int width){
        //Calculate Lmax
        int Lmax[] = new int[height.length];
        Lmax[0] = height[0];
        for(int i=1;i<height.length;i++){
            Lmax[i] = Math.max(height[i],Lmax[i-1]);
        }

        //calculate Rmax
        int Rmax[] = new int[height.length];
        Rmax[height.length-1] = height[height.length-1];
        for(int i=height.length-2;i>=0;i--){
            Rmax[i] = Math.max(height[i],Rmax[i+1]);
        }

        int trappedWater = 0;
        int waterLevel = 0;
        //Loop to check trapped water for each bar
        for(int i=0;i<height.length;i++){
            waterLevel = Math.min(Lmax[i],Rmax[i]);
            trappedWater += (waterLevel - height[i]) * width;
        }
        return trappedWater;
    }

    public static void main(String args[]){
        int height[] = {4,2,0,6,3,2,5};
        int width = 1;
        int trappedWater = trappedWater(height,width);
        System.out.println("The total trapped water is: "+trappedWater);
    }
}
