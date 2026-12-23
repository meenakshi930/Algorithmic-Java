# Introduction to methods
## What is a method?
A method is a named unit of functionality that can be invoked to perform a particular operation. In ordinary Java programs, methods are declared inside classes or interfaces.

A method can receive input, process information, modify an object's state and return a result.

**Example**: Think about an ATM. You enter an amount, the ATM processes your request, and you receive money. You do not need to understand every internal operation to use it.

Similarly, a method provides functionality that another part of a program can use without knowing every implementation detail.

**methods we used**: 

System.out.println("Hello Java");

    `println()` display information

int number = sc.nextInt();

    `nextInt()` reads an integer

double result = Math.sqrt(25);

    `sqrt()`calculates a sqaure root 

### Function vs method
Function|	Method
|--|--
General programming concept|	Functionality associated with a class or object
Can exist independently in some languages|	Java methods belong to a class or interface
Common terminology in Python and C|	Common terminology in Java

## Why do we need methods?
suppose i want to check whether three different numbers are even.
**without methods**
```
public class Main {
    public static void main(String[] args) {
        int a = 10;
        int b = 15;
        int c = 20;

        System.out.println(a % 2 == 0);
        System.out.println(b % 2 == 0);
        System.out.println(c % 2 == 0);
    }
}
```
**with methods**

```
public class Main{
    static boolean isEven(int n){
        return n%2==0;
    }
    public static void main(String[] args){
        System.out.println(isEven(10));
        System.out.println(isEven(15));
        System.out.println(isEven(20));
    }
}
output: true
        false
        true
```
## Advantages of methods
Advantage|	Explanation
|--|--
Code reusability	|Use the same logic multiple times
Modularity	|Divide large programs into smaller operations
Readability	|Meaningful method names explain program behavior
Maintainability	|Change an implementation in one place
Debugging|	Isolate problems in individual methods
Abstraction|	Hide unnecessary implementation details
Testability|	Test individual operations independently
DRY principle|	Don't Repeat Yourself

## Types of methods based on origin
### Predefined or library methods
Methods provided by Java's standard library or another existing library.

```
public class Main {
    public static void main(String[] args) {

        System.out.println(Math.max(10, 20));
        System.out.println(Math.min(10, 20));
        System.out.println(Math.sqrt(49));
        System.out.println(Math.abs(-25));
        System.out.println(Math.pow(2, 3));
    }
}
```
**Some commonly used library methods:**
Class|	Method|	Purpose
|--|--|--
Math|	max()|	Maximum value
Math|	min()|	Minimum value
Math|	sqrt()|	Square root
Math|	abs()	|Absolute value
String|	length()|	String length
String|	charAt()|	Character at an index
String|	equals()|	Content comparison
Scanner|	nextInt()|	Read an integer
Scanner|	nextLine()|	Read a line
Arrays|	sort()	|Sort an array
### User-defined methods
Methods created by programmers according to application requirements.
```
static int calculateSquare(int num){
    return num*num;
}
```
## Method declaration and syntax
**Syntax**

        modifiers returnType methodName(parameters) {
        // Method body
    }

**Example**

    public static int add(int a,int b){
        return a+b;
    }
![](./images\download.svg)

### Access modifier
Controls where the method can be accessed.

    public void display(){

    }
Java provides `public`, `private`, `protected` and package access (when no access modifier is specified).