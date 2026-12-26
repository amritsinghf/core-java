package arrays;

import java.util.Arrays;
import java.util.Scanner;

public class ConcatenationArray {
    static void main() {
        int [] arr = {1,2,1};

        int [] result = getConcatenation(arr);
        System.out.println(Arrays.toString(result));
    }
    public static int [] getConcatenation(int [] nums){
        int n = nums.length;
        int [] arr = new int[2*n];
        for (int i = 0; i < n; i++) {
            arr[i] = nums[i];
            arr[n + i] = nums[i];
        }

        return arr;
    }
}
