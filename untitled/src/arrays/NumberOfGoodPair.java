package arrays;

import java.util.Arrays;
import java.util.Scanner;

public class NumberOfGoodPair {
    public  static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the length of array: ");
        int num = sc.nextInt();

        int [] arr = new int[num];

        for (int i = 0; i < arr.length; i++) {
            System.out.print("Enter the value at index " + i + ": ");
            arr[i] = sc.nextInt();
        }

        System.out.println(numIdenticalPairs(arr));
    }

    public  static int numIdenticalPairs(int [] nums){
        int count = 0;
        int [] freq = new int[101];
        // Brute force approach
//        for (int i = 0; i < nums.length; i++) {
//            for (int j = i + 1; j < nums.length; j++) {
//                if(nums[i] == nums[j]){
//                    count++;
//                }
//            }
//        }

        for(int num: nums){
            count += freq[num];
            freq[num]++;
        }

        return count;
    }
}
