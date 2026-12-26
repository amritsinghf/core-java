package arrays;

import java.util.Arrays;
import java.util.Scanner;

public class SmallerNumbers {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

//        System.out.println("Enter the length of array: ");
//        int num = sc.nextInt();
//
//        int [] arr = new int[num];
//
//        for (int i = 0; i < arr.length; i++) {
//            System.out.print("Enter the value at index " + i + ": ");
//            arr[i] = sc.nextInt();
//        }

        int[] result = smallerNumber(new int[]{8, 1, 2, 2, 3});

        System.out.println(Arrays.toString(result));

    }


    public static int [] smallerNumber(int [] nums){
        int [] newSmallerArray = new int[nums.length];

        for (int i = 0; i < nums.length; i++) {
            int count = 0;
            for (int j = 0; j < nums.length; j++) {
                    if(nums[j] < nums[i]){
                        count++;
                    }
            }
            newSmallerArray[i] = count;
        }
        return newSmallerArray;
    }
}
