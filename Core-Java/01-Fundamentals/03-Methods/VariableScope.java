import java.util.Scanner;

public class Scope  {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = 10;
        String name = "mee";
// a can be use in this only it will not work in random();
        {
            /* int a =80;
            already initialised outside the block in the same method,
            hence we cant intialised again, but we can change it

  */
             a = 90;// reassign the original ref variable to some other value
            System.out.println(a);

             int c= 97;
             // value initialised in this block. will remain in block

            name = "Rahul";
            System.out.println(name);
        }
        int c =877;
        System.out.println(c);
      //  System.out.println(c);// can't use outside the block
        System.out.println(a);
        System.out.println(name);
// scoping in for loops
        for (int i = 0; i < 4; i++) {
            System.out.println(i);
            
        }

        
    }
    static void random(){
        int num=10;
        System.out.println(num);
         //num can be use in this only it will not work in main().

    }
    /*
    anything initialised outside the block can't initialised again but can update/reassign
    anything intialized the block cannt use outside the block but can intialised outside the block

Variables declared outside a block
• Can update/assign inside the block
• Can't re-declare (re-initialize with a type) inside the block


Variables declared inside a block
• Can't use outside the block
• Can declare again outside the block

     */
}
