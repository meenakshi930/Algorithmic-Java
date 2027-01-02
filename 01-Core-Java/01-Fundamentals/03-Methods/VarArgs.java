import java.util.Arrays;

public class VarArgs {
    public static void main(String[] args) {
        // we use it when we don't know fix number od parameter
        fun(2,3,4,87,11);
        // can work with empty  fun();
        fun();
        //multiple(1,5,"mee",45);

        demo(22,77,44);
        demo("mee","rahul");
    }
    static void fun(int ...v){
        System.out.println(Arrays.toString(v));
    }


    static void demo(int ...v){
        System.out.println(Arrays.toString(v));
    }

    static void demo(String ...v){
        System.out.println(Arrays.toString(v));
    }
//    static void multiple(int a, int b, String ...v, int ...s){
//        System.out.println(Arrays.toString(v));
//    }
//    1. Only one varargs parameter is allowed per method.
//    2. The varargs parameter must be the last parameter in the method signature









}
