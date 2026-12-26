package arrays;

import java.util.ArrayList;
import java.util.Scanner;

public class ArrayListExample {
    static void main() {
        Scanner sc = new Scanner(System.in);
//        ArrayList<Integer> list = new ArrayList<>();
//
//        for (int i = 0; i < 10; i++) {
//            list.add(sc.nextInt());
//        }
//
//        System.out.println(list);
        
        ArrayList<ArrayList<Integer>> lists = new ArrayList<>();

        for (int i = 0; i < 3; i++) {
            lists.add(new ArrayList<>());
        }

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                lists.get(i).add(sc.nextInt());
            }
            
        }
    }
}
