import java.util.Scanner;

public class MethodsDemo {
    public static void main(String[] args) {

        /*
        syntax of method :
        return_type name(arguments){
        return statement
        - void -> no return (sysout)
        - int -> return integer value
        - String -> return String
        }
        */
        Scanner sc = new Scanner(System.in);
        greeting();
        sum(sc);
        int ans = sum2(sc);
        System.out.println("sum is:"+ans);
        String output= name(sc);
        System.out.println("name is:  "+output);
    }
     static void sum(Scanner sc){

         System.out.print("enter number 1");
         int num1=  sc.nextInt();
         System.out.print("enter number 2");
         int num2=  sc.nextInt();
        int sum=num1+num2;
        System.out.println("sum: "+ sum);

}
    static void greeting(){
    System.out.println("hello Methods");
}
    static int sum2(Scanner sc ){

        System.out.print("enter number 1");
        int num1=  sc.nextInt();
        System.out.print("enter number 2");
        int num2=  sc.nextInt();
        int sum1=num1+num2;
        return sum1;
        //System.out.println("hii"); this line error . error is java: unreachable statement
    }
    static String name(Scanner sc){
        System.out.println("enter name");
        String name= sc.next();
        return name;
    }
}
