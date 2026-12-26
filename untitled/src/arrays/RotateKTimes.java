package arrays;

public class RotateKTimes {
    public static void main(String[] args){
        int num = 12345678;

        int k = 4;

        int rotateNumber = rotateKTime(num, k);
        System.out.println(rotateNumber);
    }
    public static int rotateKTime(int num, int k){
        int temp = num;
        int digit = 0;
        while(temp > 0){
            temp = temp / 10;
            digit++;
        }

        k = k % digit;
        if(k < 0){
            k = k + digit;
        }
        int div = 1;
        int mul = 1;


        for (int i = 1; i <= digit; i++) {
            if(i<=k){
                div = div * 10;
            }else{
                mul = mul * 10;
            }
        }

        int q = num / div;
        int r = num % div;
        int result = (r * mul) + q;
        return result;
    }
}
