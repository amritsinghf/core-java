package arrays;

import java.util.Arrays;
import java.util.Scanner;

public class BuildArrayPermutation {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int [] nums = {0,2,1,5,3,4};

        int [] result = buildArray(nums);
        
        System.out.println(Arrays.toString(result));
    }
    
    public static int [] buildArray(int [] nums){
        int [] arr = new int[nums.length];
        for (int i = 0; i < nums.length; i++) {
            arr[i] = nums[nums[i]];
        }

        return arr;
    }
}
