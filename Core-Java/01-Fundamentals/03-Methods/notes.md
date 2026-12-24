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

### Non-access modifier
Controls additional characteristics of the method.

    static void display() {

    }
Examples include `static`, `final`, `abstract` and `synchronized`.

### Return type
Specifies the kind of result produced by the method.

    int calculate(){
        return 100;
    }
- If no value is returned, use `void`.

### Method name
Identifies the method.

    calculateSalary()
    findMaximum()
    isPrime()
- Java convention is to use meaningful `camelCase` names.

### Parameter list
- Specifies the inputs accepted by the method.

        static int add(int a, int b)

- The parameter list can also be empty.

        static void greet()
### Method body
Contains the implementation.

    {
        int result = a + b;
        return result;
    }
### Method declaration vs implementation

    static int add(int a, int b) {
        return a + b;
    }


The **declaration** describes the  `method's characteristics`, while the body **implements** its `behavior`.

Some methods, such as abstract methods, are declared without an implementation body.

## Method calling and execution flow
Defining a method does not automatically execute its body.
    public class Methods {

    static void greet() {
        System.out.println("Inside greet method");
    }

    public static void main(String[] args) {
        System.out.println("Before method call");

        greet();

        System.out.println("After method call");
        }
    }
    output:
    Before method call
    Inside greet method
    After method call

```mermaid
flowchart LR
    subgraph MAIN["main()"]
        direction TB
        A["Start execution"] --> B["Print Before"]
        B --> C["greet()"]
        C ~~~ D["Print After"]
        D --> E["End execution"]
    end

    subgraph GREET["greet()"]
        direction TB
        F["Print message"] --> G["Return"]
    end

    C -->|Call| F
    G -->|Return| D

    classDef step fill:#161b22,stroke:#30363d,color:#ffffff
    classDef method fill:#071a10,stroke:#238636,color:#ffffff

    class A,B,C,D,E step
    class F,G method

    style MAIN fill:#0d1117,stroke:#8b949e,stroke-width:2px,color:#ffffff
    style GREET fill:#06120b,stroke:#238636,stroke-width:2px,color:#ffffff

    linkStyle 5 stroke:#3b82f6,stroke-width:2px,color:#3b82f6
    linkStyle 6 stroke:#22c55e,stroke-width:2px,color:#22c55e
```
### Can a method be called before its declaration?
Yes.

    public class Main {

    public static void main(String[] args) {
        greet();
    }

    static void greet() {
        System.out.println("Hello");
     }
    }
## Parameters and arguments

Consider the following method:

    static int add(int a, int b) {
        return a + b;
    }


Calling it:

    int result = add(10, 20);

Here, `a` and `b` are parameters, while `10` and `20` are arguments.

Parameters	|Arguments|
|--|--
Declared in a method|	Supplied during invocation
Receive values|	Provide values
Have declared types	|Can be literals, variables or expressions
Formal parameters	|Actual arguments

#### different ways to pass arguments

    add(10, 20);       // Literals

    int x = 10;
    int y = 20;

    add(x, y);         // Variables

    add(x + 5, y * 2); // Expressions

**Rules to remember**

For ordinary fixed-arity methods, the number and order of arguments must match the parameters, and their types must be compatible under Java's invocation conversion rules.

        static void display(int age, String name) {
            System.out.println(name + " " + age);
    }


    display(20, "Java"); // Valid

    display("Java", 20); // Compilation error

## Return types and return statements
The return statement transfers control back to the caller and, when applicable, provides a result.
**Returning a primitive value**

    static int square(int n) {
        return n * n;
    }
**Returning a boolean**

    static boolean isPositive(int n) {
        return n > 0;
    }

**Returning a reference**

    static String getMessage() {
        return "Welcome to Java";
    }
**Returning an array**

    static int[] getNumbers() {
        return new int[]{10, 20, 30};
    }
**The void return type**

    static void greet() {
        System.out.println("Hello");
    }


A  `void` method does not produce a return value.

It can still use an empty return statement to exit early.

    static void checkAge(int age) {

        if (age < 0) {
            System.out.println("Invalid age");
            return;
        }

        System.out.println("Valid age");
    }

**Multiple return statements**

A method can contain multiple return statements.

    static String checkNumber(int n) {

        if (n > 0) {
            return "Positive";
        }

        if (n < 0) {
            return "Negative";
        }

        return "Zero";
    }
Only the return statement reached during that invocation is executed.

**Missing return statement**

Incorrect:
    static int check(int n) {
        if (n > 0) {
            return n;
        }
    }


The compiler reports an error because execution could reach the end without returning an integer.

Correct:

    static int check(int n) {
        if (n > 0) {
            return n;
        }

        return 0;
    }

#### Return vs print
    static void printSum(int a, int b) {
        System.out.println(a + b);
    }


    static int calculateSum(int a, int b) {
        return a + b;
    }


return	|System.out.println()
|--|--
Provides a result to the caller	|Displays information
Exits the method|	Normally continues execution
Result can be reused|	Printed result is not returned
Important for DSA|	Useful for output and debugging

### Four types of methods
Methods can be grouped according to whether they receive parameters and return values.
![alt text](image-1.png)

**Type 1 — No parameters and no return value**

    static void greet() {
        System.out.println("Welcome");
    }


`Invocation:`

    greet();


**Type 2 — Parameters but no return value**

    static void printSquare(int n) {
        System.out.println(n * n);
    }


`Invocation:`

    printSquare(5);


**Type 3 — No parameters but a return value**
    static int getNumber() {
        return 100;
    }


`Invocation:`

    int n = getNumber();


**Type 4 — Parameters and return value**

    static int multiply(int a, int b) {
        return a * b;
    }


`Invocation:`

    int result = multiply(5, 4);