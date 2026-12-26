package arrays;

public class MaximumWealth {
    public static void main(String[] args){
        int [] [] nums = {
                {1,2,3},
                {3,2,1}
        };
        int result = maximumWealth(nums);
        System.out.println(result);
    }

    public static int maximumWealth(int [][] nums){
        int max = Integer.MIN_VALUE;

        for (int i = 0; i < nums.length; i++) {
            int sum = 0;
            for (int j = 0; j < nums[i].length; j++) {
                sum += nums[i][j];
            }
            if (sum > max) {
                max = sum;
            }
        }

        return max;
    }
}
