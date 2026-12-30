

public class MethodOverloading {
    public static void main(String[] args) {
        fun(67);
        fun("mee");

       float fresult=  sum(3.5f,4.7f);
        System.out.println(fresult);

        int iresult= sum(9,22);
         System.out.println(iresult);

    }
    static void fun(int a){
        System.out.println("first one");
        System.out.println(a);
    }

    static void fun(String name){
        System.out.println("second one");
        System.out.println(name);
    }
    static int sum(int a, int b){
        return a+b;
    }
    static float sum(float a, float b){
        return a+b;
    }
}
// it works  on compile time.
// name of method same but parameter should be different in them