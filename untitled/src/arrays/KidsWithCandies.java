package arrays;

import java.util.ArrayList;
import java.util.Scanner;

public class KidsWithCandies {
    public static void main(String[] args){
        int [] arr = {2,3,5,1,3};
        int extraCandied = 3;

        ArrayList<Boolean> list = new ArrayList<>();

        int n = arr.length;
        int max = Integer.MIN_VALUE;

        for (int i = 0; i < arr.length; i++) {
            if(arr[i] > max){
                max = arr[i];
            }
        }
        for (int i = 0; i < arr.length; i++) {
            if(arr[i] + extraCandied >= max){
                list.add(true);
            }else{
                list.add(false);
            }
        }
        System.out.println(list);
    }
}
