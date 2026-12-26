package arrays;

import java.util.Arrays;

public class MoveZeroToEnd {
    public static void main(String[] args){

        int [] result = moveZeroToEnd(new int[]{0,1,0,3,12});
        System.out.println(Arrays.toString(result));
    }

    public static int [] moveZeroToEnd(int [] nums){
//        int index = 0;
//        int count = 0;
//        for (int i = 0; i < nums.length; i++) {
//            if(nums[i] != 0){
//                nums[index] = nums[i];
//                index++;
//                count++;
//            }
//        }
//
//
//        for (int i = count; i < nums.length; i++) {
//            nums[i] = 0;
//        }
//
//        return nums;


        int left = 0;
        for (int i = 0; i < nums.length; i++) {
            if(nums[i] != 0){
                int temp = nums[i];
                nums[i] = nums[left];
                nums[left] = temp;
                left++;
            }
        }

        return nums;
    }
}
