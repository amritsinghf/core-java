package arrays;

public class HighestAltitute {
    public static void main(String [] args){
        int [] nums = {-4,-3,-2,-1,4,3,2};

        int result = findHighestAltitute(nums);
        System.out.println(result);
    }

    public static int findHighestAltitute(int [] nums){
        int maxAltitute = 0;
        int altitute = 0;
        for (int i = 0; i < nums.length; i++) {
            maxAltitute = maxAltitute + nums[i];
            if(maxAltitute > altitute){
                altitute = maxAltitute;
            }
        }

        return altitute;
    }
}
