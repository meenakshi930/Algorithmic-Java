public class VariableScope {

    // Class-level variable
    static int globalNumber = 100;
    static int x=90;// this will be shadowed at line 79

    // Instance variable
    int instanceNumber = 200;

    public static void main(String[] args) {

        // 1. Method Scope
        int a = 10;
        String name = "Mee";

        // These local variables cannot be accessed
        // directly inside another method.

        // 2. Block Scope
        {
            // int a = 80; // Compilation error

            // Cannot redeclare a local variable
            // within its overlapping scope.

            a = 90; // Reassignment is allowed
            System.out.println(a);

            int c = 97;
            System.out.println(c);

            name = "Rahul";
            System.out.println(name);
        }

        // System.out.println(c); // Compilation error

        // The previous c is no longer in scope.
        // Therefore, a new variable can be declared.

        int c = 877;
        System.out.println(c);

        // Updated values
        System.out.println(a);
        System.out.println(name);

        // 3. Loop Scope
        for (int i = 0; i < 4; i++) {
            System.out.println(i);
        }

        // System.out.println(i); // Compilation error

        // 4. Conditional Block Scope
        if (a > 50) {
            int result = 500;
            System.out.println(result);
        }

        // System.out.println(result); // Compilation error

        // 5. Another Method's Scope
        random();

        // 6. Parameter Scope
        display(50);

        // 7. Class-level Scope
        System.out.println(globalNumber);

        // 8. Instance Variable
        VariableScope obj = new VariableScope();
        System.out.println(obj.instanceNumber);


        // 9. Variable Shadowing

        System.out.println(x); // 90 (class variable)

        int x; // Local variable shadows the class variable

        // System.out.println(x);
        // Compilation error: variable x might not have been initialized

        x = 120;

        System.out.println(x); // 120 (local variable)

// Accessing the shadowed class variable
        System.out.println(VariableScope.x); // 90

        fun(); // 90
    }

    static void random() {
        int num = 10;
        System.out.println(num);

        // num is local to this method.
        // System.out.println(a); // Compilation error
    }

    static void display(int value) {
        // value is a method parameter.
        System.out.println(value);
    }
    static void fun(){
        System.out.println(x); // 90
    }
}
// Shadowing hides the class variable by its simple name. It does not modify or destroy the class variable.