class Solution {
    public static void main(String[] args) {
        int a = 10;
        int b = 3;

        // Arithmetic operators
        System.out.println("Addition: " + (a + b));
        System.out.println("Subtraction: " + (a - b));
        System.out.println("Multiplication: " + (a * b));
        System.out.println("Integer division: " + (a / b));
        System.out.println("Remainder: " + (a % b));

        // Unary operators
        System.out.println("Unary plus: " + (+a));
        System.out.println("Post-increment: " + (a++)); // Prints 10, then a becomes 11
        System.out.println("Pre-increment: " + (++a));  // a becomes 12, then prints 12
        System.out.println("Post-decrement: " + (b--)); // Prints 3, then b becomes 2
        System.out.println("Pre-decrement: " + (--b));  // b becomes 1, then prints 1
        System.out.println("Negation: " + (-a));

        // Assignment operators
        a += 5;
        System.out.println("After a += 5: " + a); // 17

        a -= 3;
        System.out.println("After a -= 3: " + a); // 14

        a *= 2;
        System.out.println("After a *= 2: " + a); // 28

        a /= 4;
        System.out.println("After a /= 4: " + a); // 7

        a %= 4;
        System.out.println("After a %= 4: " + a); // 3

        // Relational and equality operators
        System.out.println("a > b: " + (a > b));
        System.out.println("a < b: " + (a < b));
        System.out.println("a >= b: " + (a >= b));
        System.out.println("a <= b: " + (a <= b));
        System.out.println("a == b: " + (a == b));
        System.out.println("a != b: " + (a != b));

        // Logical operators
        System.out.println("Logical AND: " + ((a > 0) && (b > 0))); // true
        System.out.println("Logical OR: " + ((a > 0) || (b > 0)));  // true
        System.out.println("Logical NOT: " + (!(a > 0)));           // false

        // Ternary operator
        int max = (a > b) ? a : b;
        System.out.println("Maximum: " + max); // 3

        // Bitwise operators
        System.out.println("Bitwise AND: " + (a & b));  // 1
        System.out.println("Bitwise OR: " + (a | b));   // 3
        System.out.println("Bitwise XOR: " + (a ^ b));  // 2
        System.out.println("Bitwise complement: " + (~a)); // -4

        // Shift operators
        System.out.println("Left shift: " + (a << 2));          // 12
        System.out.println("Signed right shift: " + (a >> 1));   // 1
        System.out.println("Unsigned right shift: " + (a >>> 1)); // 1

        // A negative value shows the difference between >> and >>>
        System.out.println("-8 >> 1: " + (-8 >> 1));     // -4
        System.out.println("-8 >>> 1: " + (-8 >>> 1));   // 2147483644

        // instanceof operator
        Object obj = "Java";
        System.out.println("obj instanceof String: " + (obj instanceof String));   // true
        System.out.println("obj instanceof Integer: " + (obj instanceof Integer)); // false
    }
}