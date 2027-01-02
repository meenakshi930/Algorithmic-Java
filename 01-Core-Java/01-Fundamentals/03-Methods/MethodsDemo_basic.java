import java.util.Scanner;

public class MethodsDemo_basic {
    public static void main(String[] args) {

        /*
        syntax of method :
        return_type name(arguments){
        return statement
        - void -> no return (sysout)
        - int -> return integer value
        - String -> return String
        why we require static in starting of method:
           because main() is static and
           a static method cannot directly call a non-static method
           without creating an object of the class first.
        }
        */
        Scanner sc = new Scanner(System.in);
        greet();
        printSum(sc);

        int ans = calculateSum(sc);
        System.out.println("sum is:"+ans);

        String output= readName(sc);
        System.out.println("name is:  "+output);

        sc.close();
    }
     static void printSum(Scanner sc){

         System.out.print("Enter number 1:");
         int num1=  sc.nextInt();
         System.out.print("Enter number 2:");
         int num2=  sc.nextInt();
        int sum=num1+num2;
        System.out.println("sum: "+ sum);

}
    static void greet(){
    System.out.println("hello Methods");
}
    static int calculateSum(Scanner sc ){

        System.out.print("Enter number 1:");
        int num1=  sc.nextInt();
        System.out.print("Enter number 2:");
        int num2=  sc.nextInt();
        int sum1=num1+num2;
        return sum1;
        //System.out.println("hii"); this line error . error is java: unreachable statement
    }
    static String readName(Scanner sc){
        System.out.println("enter name");
        String name= sc.next();
        return name;
    }

}

