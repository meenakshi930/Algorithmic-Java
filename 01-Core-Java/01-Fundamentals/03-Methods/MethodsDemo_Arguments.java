
import java.util.Arrays;
import java.util.Scanner;

public class MethodsDemo_Arguments {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int ans= sum(2,4);
        System.out.println(ans);

        System.out.println("enter name ");
        String name= sc.next();
        String personalised= greet(name);
        System.out.println(personalised);

        changeName(name);
        System.out.println(name);

        int a = 10;
        int b = 16;
        System.out.println("Before swap: " + a + " " + b);
        swap(a, b);
        System.out.println("After swap: " + a + " " + b);

        String s1="iron man";
        greet1(s1);

        int[] arr= {1,2,4,6,7};
        changeArray(arr);
        System.out.println(Arrays.toString(arr));// toString() : built-in method


        sc.close();
    }
    static int sum(int a, int b){
        int sum=a+b;
        return sum;
    }
    static String greet(String A){
        String message= A + " is a techie";
        return message;
    }
    static void swap(int a, int b){
        int temp = a;
        a = b;
        b = temp;

        System.out.println("Inside swap: " + a + " " + b);
    }
    static void changeName(String name){
        name= "rahul";
    }
    static void greet1(String s){
        System.out.println(s);

    }
    static void changeArray(int[] num){
        num[0]=99;
    }
// now nums and original arr will change .because we are modifying it
 //if we make a change to the object via this ref variable,
// same object will be changed.
}
