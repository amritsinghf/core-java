package arrays;

import java.util.Arrays;

public class TargetArray {
    public static void main(String[] args){
        int [] nums = {5,6,7,8};
        int [] index = {0,0,1,2};

        int [] resultArray = createTargetArray(nums, index);

        System.out.println(Arrays.toString(resultArray));
    }

    public static int [] createTargetArray(int [] nums, int [] index){

        int [] newArray = new int [nums.length];

        
        for (int i = 0; i < nums.length; i++) {
            int indexVal = index[i];
            int numVal = nums[i];

            for (int j = i - 1; j >= indexVal ; j--) {
                newArray[j + 1] = newArray[j];
            }

            newArray[indexVal] = numVal;
        }

        return newArray;
    }
}
