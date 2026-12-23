import java.util.Scanner;

public class Loops {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        // Basic example: Print even numbers from 2 to 10
        for (int i = 2; i <= 10; i += 2) {
            System.out.println(i);
        }
        System.out.println();

        // Basic example: Print numbers from 0 to 10 in a single line
        for (int i = 0; i <= 10; i++) {
            System.out.print(i + " ");
        }
        System.out.println();

        // 1. Print numbers from 1 to N
        System.out.print("Numbers from 1 to N: ");
        for (long i = 1; i <= n; i++) {
            System.out.print(i + " ");
        }
        System.out.println();

        // 2. Print numbers in reverse order
        System.out.print("Reverse order: ");
        for (int i = n; i >= 1; i--) {
            System.out.print(i + " ");
        }
        System.out.println();

        // 3. Print even and odd numbers
        System.out.print("Even numbers: ");
        for (long i = 1; i <= n; i++) {
            if (i % 2 == 0) {
                System.out.print(i + " ");
            }
        }
        System.out.println();

        System.out.print("Odd numbers: ");
        for (long i = 1; i <= n; i++) {
            if (i % 2 != 0) {
                System.out.print(i + " ");
            }
        }
        System.out.println();

        // 4. Sum of first N natural numbers
        long sum = 0;
        if (n < 0) {
            System.out.println("Sum requires a non-negative number.");
        } else {
            for (long i = 1; i <= n; i++) {
                sum += i;
            }
            System.out.println("Sum: " + sum);
        }

        // 5. Multiplication table
        System.out.println("Multiplication table:");
        for (int i = 1; i <= 10; i++) {
            System.out.println(n + " x " + i + " = " + ((long) n * i));
        }

        // 6. Factorial of a number
        long fact = 1;
        if (n < 0) {
            System.out.println("Factorial is not defined for negative numbers.");
        } else if (n > 20) {
            System.out.println("Factorial exceeds the long data type range.");
        } else {
            for (int i = 2; i <= n; i++) {
                fact *= i;
            }
            System.out.println("Factorial: " + fact);
        }

        // 7. Count digits in a number
        // Preserve n and use a temporary variable for digit manipulation.
        long num = Math.abs((long) n);
        long temp = num;
        int count = 0;
        do {
            count++;
            temp /= 10;
        } while (temp > 0);
        System.out.println("Digit count: " + count);

        // 8. Sum of digits
        int sumd = 0;
        temp = num;
        for (; temp > 0; temp /= 10) {
            int digit = (int) (temp % 10);
            sumd += digit;
        }
        System.out.println("Sum of digits: " + sumd);

        // 9. Reverse a number
        long reversed = 0;
        temp = num;
        for (; temp != 0; temp /= 10) {
            long digit = temp % 10;
            reversed = reversed * 10 + digit;
        }
        if (n < 0) {
            reversed = -reversed;
        }
        System.out.println("Reversed: " + reversed);

        // 10. Palindrome number (negative numbers are not palindromes)
        if (n >= 0 && reversed == n) {
            System.out.println("Palindrome Number");
        } else {
            System.out.println("Not a Palindrome Number");
        }

        sc.close();
    }
}
