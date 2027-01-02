package Practice;

import java.util.Scanner;

public class ArmstrongNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number: ");
        int n= sc.nextInt();


        boolean result = Armstrong(n);
        System.out.println(result);
    }
    static boolean Armstrong(int n){
        //base case
        if(n<0){
            return false;
        }
        if(n==0){
            return true;
        }
        // count first how many digits
        int num= n;
        int count=0;
        while(num>0){
            num/=10;
            count++;
        }
        // Calculate the sum of each digit raised to the power of 'count
        num=n;
        int sum=0;
        while(num>0){
            int digit=num%10;
            sum+=(int)Math.pow(digit,count);
            num/=10;
        }
        return sum==n;
    }
}
