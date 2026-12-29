# Methods in Java

> Java Fundamentals — Chapter 03  
> Repository: Algorithmic-Java  
> Module: Core Java

---

## Table of Contents

1. Introduction to Methods
2. Function vs Method
3. Advantages of Methods
4. Types of Methods
5. Method Declaration and Syntax
6. Method Modifiers
7. Method Calling
8. Return Types and Return Statement
9. Four Types of Methods
10. Parameters and Arguments
11. Pass-by-Value in Java
12. Variable Scope and Lifetime
13. Static vs Instance Methods
14. Method Signature
15. Method Overloading
16. Variable-Length Arguments (VarArgs)
17. Call Stack and Method Execution
18. Recursion
19. Generic Methods
20. Modern Java Methods
21. Time and Space Complexity
22. Common Errors
23. Best Practices
24. Interview Questions
25. Quick Revision
26. Practical Implementation
27. References

---

## 1. Introduction to Methods

A method is a named block of code designed to perform a
specific task.

Methods allow us to divide a large program into smaller,
manageable and reusable blocks of code.

A method can:

- Accept input through parameters.
- Perform calculations or operations.
- Return a result.
- Modify the state of an object.
- Perform a task without returning a value.

In Java, methods are associated with classes or interfaces.

### Example

```java
class MethodsDemoBasic {

    static void greet() {
        System.out.println("Hello, Java!");
    }

    public static void main(String[] args) {
        greet();
    }
}
```

### Output

```text
Hello, Java!
```

Here:

- `greet()` is a user-defined method.
- `main()` is the entry point of this program.
- `greet()` is called from the main method.
- The method performs a task without returning a value.

### Basic Working of a Method

```mermaid
flowchart TD
    A[Program starts] --> B[Main method]
    B --> C[Method call]
    C --> D[Execute method body]
    D --> E[Return control to caller]
    E --> F[Continue execution]
```

---

## 2. Function vs Method

A function is a reusable block of code that performs a
specific operation.

A method is a function associated with a class or object.

Java does not support ordinary standalone function
declarations outside a class-like context.

### Comparison

| Feature | Function | Method |
|---|---|---|
| Association | Can exist independently in some languages | Associated with a class or object |
| Invocation | Called using its name | Called through its name, class or object |
| Object state | Not necessarily associated with an object | Instance methods can access object state |
| Examples | Python, C | Java, C# |

### Python Function

```python
def add(a, b):
    return a + b
```

### Java Method

```java
class Calculator {

    static int add(int a, int b) {
        return a + b;
    }
}
```

---

## 3. Advantages of Methods

### 3.1 Code Reusability

A method can be written once and called multiple times.

```java
static void greet() {
    System.out.println("Welcome!");
}
```

```java
greet();
greet();
greet();
```

### 3.2 Modularity

Large programs can be divided into smaller independent tasks.

```mermaid
flowchart TD
    A[Calculator Program]
    A --> B[Addition Method]
    A --> C[Subtraction Method]
    A --> D[Multiplication Method]
    A --> E[Division Method]
```

### 3.3 Readability

Meaningful method names make programs easier to understand.

```java
calculateSalary();
validatePassword();
displayResult();
```

### 3.4 Maintainability

Changes can be made inside a method without rewriting
every place where that method is called.

### 3.5 Debugging and Testing

Individual methods can be tested independently.

### 3.6 Abstraction

Methods allow callers to use functionality without knowing
every detail of its internal implementation.

Example:

```java
double result = Math.sqrt(25);
```

We can use `Math.sqrt()` without implementing the
square-root algorithm ourselves.

---

## 4. Types of Methods

Methods can be classified according to their origin:

1. Predefined or library methods
2. User-defined methods

### 4.1 Predefined Methods

Predefined methods are methods provided by Java's
standard libraries.

Examples:

| Method | Purpose |
|---|---|
| `Math.sqrt()` | Calculates square root |
| `Math.pow()` | Calculates a power |
| `Math.max()` | Returns the larger value |
| `Math.min()` | Returns the smaller value |
| `Math.abs()` | Returns absolute value |
| `String.length()` | Returns string length |
| `String.toUpperCase()` | Converts string to uppercase |
| `Arrays.sort()` | Sorts an array |
| `System.out.println()` | Prints output |

### Example

```java
public class LibraryMethods {

    public static void main(String[] args) {

        System.out.println(Math.sqrt(64));
        System.out.println(Math.max(10, 20));
        System.out.println(Math.abs(-15));

        String name = "Java";

        System.out.println(name.length());
        System.out.println(name.toUpperCase());
    }
}
```

### Output

```text
8.0
20
15
4
JAVA
```

### 4.2 User-Defined Methods

Methods created by programmers to perform custom tasks
are called user-defined methods.

```java
static int add(int a, int b) {
    return a + b;
}
```

---

## 5. Method Declaration and Syntax

### General Syntax

```java
accessModifier nonAccessModifier returnType methodName(
    parameterList
) {
    // Method body
}
```

Not every method requires an explicit access modifier,
a non-access modifier or parameters.

### Example

```java
public static int add(int a, int b) {
    return a + b;
}
```

### Components of a Method

| Component | Example | Description |
|---|---|---|
| Access modifier | `public` | Controls accessibility |
| Non-access modifier | `static` | Associates method with class |
| Return type | `int` | Type of returned value |
| Method name | `add` | Identifies the method |
| Parameters | `int a, int b` | Receive input values |
| Method body | `{ ... }` | Contains executable statements |
| Return statement | `return a + b;` | Returns result to caller |

### Method Declaration Structure

```mermaid
flowchart TD
    A[Method Declaration]
    A --> B[Modifiers]
    A --> C[Return Type]
    A --> D[Method Name]
    A --> E[Parameter List]
    A --> F[Method Body]
    B --> G[Access Modifiers]
    B --> H[Non-access Modifiers]
```

### Method Naming Conventions

Java methods generally follow camelCase naming.

Correct:

```java
calculateSum()
getStudentName()
isPrime()
displayResult()
```

Poor naming conventions:

```java
CalculateSum()
get_student_name()
DISPLAYRESULT()
```

These names may be syntactically valid but do not follow
standard Java method naming conventions.

Method names should usually describe an action.

---

## 6. Method Modifiers

Modifiers define the accessibility and behavior of methods.

They are broadly classified into:

- Access modifiers
- Non-access modifiers

### 6.1 Access Modifiers

| Modifier | Same Class | Same Package | Subclass Outside Package | Other Packages |
|---|---|---|---|---|
| `public` | Yes | Yes | Yes | Yes |
| `protected` | Yes | Yes | Restricted access | No |
| Package-private | Yes | Yes | No | No |
| `private` | Yes | No | No | No |

Package-private access is obtained by omitting an explicit
access modifier. There is no `default` access-modifier keyword.

Protected access outside the package has additional
inheritance-related restrictions.

### Public Method

```java
public void display() {
    System.out.println("Public method");
}
```

A public method can be accessed wherever its declaring
type is accessible.

### Private Method

```java
private void validate() {
    System.out.println("Private method");
}
```

Private methods are intended for internal implementation.

### Protected Method

```java
protected void process() {
    System.out.println("Protected method");
}
```

Protected methods are accessible within the same package
and through permitted subclass access.

### Package-Private Method

```java
void show() {
    System.out.println("Package-private method");
}
```

Accessible within the same package.

### 6.2 Non-Access Modifiers

| Modifier | Purpose |
|---|---|
| `static` | Associates a method with its class |
| `final` | Prevents overriding or hiding the method |
| `abstract` | Declares a method without implementation |
| `synchronized` | Acquires a monitor lock during execution |
| `native` | Indicates implementation outside Java |

Not every modifier combination is legal.

### Static Method

```java
static void greet() {
    System.out.println("Hello");
}
```

### Final Method

```java
final void display() {
    System.out.println("Final method");
}
```

### Abstract Method

```java
abstract class Shape {

    abstract double calculateArea();
}
```

An abstract method does not have an ordinary method body.

Its implementation is provided by a concrete subclass.

### Synchronized Method

```java
synchronized void update() {
    System.out.println("Updating...");
}
```

Synchronization will be studied in detail during
multithreading.

### Native Method

```java
native void performOperation();
```

A native method is implemented through native code,
typically using JNI or related mechanisms.

> Advanced modifiers will be studied in detail during
> OOP, multithreading and advanced Java.

---

## 7. Method Calling

Method calling is the process of invoking a method
to execute its instructions.

### 7.1 Calling a Static Method

```java
public class MethodCalling {

    static void greet() {
        System.out.println("Hello");
    }

    public static void main(String[] args) {
        greet();
    }
}
```

A static method can also be called using its class name.

```java
MethodCalling.greet();
```

### 7.2 Calling an Instance Method

```java
public class MethodCalling {

    void greet() {
        System.out.println("Hello");
    }

    public static void main(String[] args) {

        MethodCalling obj = new MethodCalling();

        obj.greet();
    }
}
```

### 7.3 Calling One Method from Another

```java
public class NestedMethodCalls {

    static void first() {
        System.out.println("First method");
        second();
    }

    static void second() {
        System.out.println("Second method");
    }

    public static void main(String[] args) {
        first();
    }
}
```

### Output

```text
First method
Second method
```

### Important

Java allows methods to call other methods.

However, ordinary named methods cannot be declared
directly inside another method.

Incorrect:

```java
static void outer() {

    // Compilation error

    void inner() {
        System.out.println("Inner");
    }
}
```

---

## 8. Return Types and Return Statement

The return type specifies the type of value that a method
returns to its caller.

### Common Return Types

| Return Type | Example |
|---|---|
| `void` | No returned value |
| `int` | Integer |
| `double` | Decimal number |
| `boolean` | True or false |
| `char` | Character |
| `String` | String reference |
| `int[]` | Array reference |
| Class type | Object reference |

### 8.1 Void Method

A void method does not return a value.

```java
static void greet() {
    System.out.println("Welcome");
}
```

A void method may contain an empty return statement.

```java
static void checkAge(int age) {

    if (age < 18) {
        return;
    }

    System.out.println("Eligible");
}
```

### 8.2 Returning a Value

```java
static int add(int a, int b) {
    return a + b;
}
```

Calling the method:

```java
int result = add(10, 20);

System.out.println(result);
```

### Output

```text
30
```

### 8.3 Returning a Boolean

```java
static boolean isEven(int number) {
    return number % 2 == 0;
}
```

```java
System.out.println(isEven(10));
```

### Output

```text
true
```

### 8.4 Returning a String

```java
static String getMessage() {
    return "Learning Java";
}
```

### 8.5 Returning an Array

```java
static int[] getNumbers() {
    return new int[]{10, 20, 30};
}
```

Arrays will be studied in detail in the next chapter.

### 8.6 Return vs Print

| Return | Print |
|---|---|
| Sends a value to the caller | Displays information |
| Value can be stored | Printing does not produce a reusable result |
| Supports further computation | Primarily used for output |
| Ends current method execution | Execution normally continues |
| Uses `return` | Uses methods such as `println()` |

### Example

```java
static void printSum(int a, int b) {
    System.out.println(a + b);
}
```

```java
static int calculateSum(int a, int b) {
    return a + b;
}
```

The returned value can be reused.

```java
int result = calculateSum(10, 20);

int finalResult = result * 2;

System.out.println(finalResult);
```

### Output

```text
60
```

### 8.7 Unreachable Statements

Statements that cannot be executed are called
unreachable statements.

```java
static int calculate() {

    return 10;

    // Compilation error: unreachable statement

    System.out.println("Hello");
}
```

Once a return statement executes, control leaves the method.

### 8.8 Multiple Return Statements

A method can contain multiple return statements.

```java
static String checkNumber(int number) {

    if (number > 0) {
        return "Positive";
    }

    if (number < 0) {
        return "Negative";
    }

    return "Zero";
}
```

Only the return statement reached during that particular
execution will execute.

A non-void method must not complete normally without
returning a compatible value.

---

## 9. Four Types of Methods

Methods can be classified according to whether they accept
parameters and return values.

```mermaid
flowchart TD
    A[Methods]
    A --> B[Without Parameters]
    A --> C[With Parameters]
    B --> D[Without Return Value]
    B --> E[With Return Value]
    C --> F[Without Return Value]
    C --> G[With Return Value]
```

### Type 1: No Parameters and No Return Value

```java
static void greet() {
    System.out.println("Hello");
}
```

Calling:

```java
greet();
```

### Type 2: Parameters and No Return Value

```java
static void printNumber(int number) {
    System.out.println(number);
}
```

Calling:

```java
printNumber(10);
```

### Type 3: No Parameters but Returns a Value

```java
static int getNumber() {
    return 100;
}
```

Calling:

```java
int number = getNumber();
```

### Type 4: Parameters and Returns a Value

```java
static int add(int a, int b) {
    return a + b;
}
```

Calling:

```java
int result = add(10, 20);
```

### Comparison

| Type | Parameters | Return Value | Example |
|---|---|---|---|
| Type 1 | No | No | `void greet()` |
| Type 2 | Yes | No | `void printNumber(int n)` |
| Type 3 | No | Yes | `int getNumber()` |
| Type 4 | Yes | Yes | `int add(int a, int b)` |

---

## 10. Parameters and Arguments

Parameters and arguments allow information to be passed
to methods.

### 10.1 Parameters

Parameters are variables declared in a method's
parameter list.

```java
static int add(int a, int b) {
    return a + b;
}
```

Here, `a` and `b` are parameters.

Parameters are also called formal parameters.

### 10.2 Arguments

Arguments are the actual expressions supplied when
calling a method.

```java
add(10, 20);
```

Here, `10` and `20` are arguments.

Arguments are also called actual arguments.

### Parameters vs Arguments

| Parameters | Arguments |
|---|---|
| Declared in method definition | Supplied during method invocation |
| Receive argument values | Provide values |
| Act as local variables | Can be literals, variables or expressions |
| Example: `int a` | Example: `10` |

### Working

```mermaid
flowchart LR
    A["Method call: add(10, 20)"]
    A --> B["a = 10"]
    A --> C["b = 20"]
    B --> D["return a + b"]
    C --> D
    D --> E["Result: 30"]
```

### 10.3 Multiple Parameters

```java
static void displayStudent(
    String name,
    int age,
    double marks
) {
    System.out.println(name);
    System.out.println(age);
    System.out.println(marks);
}
```

Calling:

```java
displayStudent("Meenakshi", 20, 95.5);
```

### 10.4 Arguments as Expressions

```java
static int square(int number) {
    return number * number;
}
```

```java
int result = square(5 + 3);
```

The expression is evaluated before the method receives
its argument value.

Result:

```text
64
```

### 10.5 Passing Objects as Arguments

```java
import java.util.Scanner;

public class ScannerExample {

    static int readNumber(Scanner input) {
        return input.nextInt();
    }

    public static void main(String[] args) {

        try (Scanner input = new Scanner(System.in)) {

            int number = readNumber(input);

            System.out.println(number);
        }
    }
}
```

The method receives a copy of the reference value
that refers to the Scanner object.

The same Scanner object can therefore be used by
both methods.

### 10.6 Rules for Arguments

- Arguments must match an applicable method declaration.
- Their order matters.
- Their types must be compatible with parameter types.
- The number of arguments must match, except when
  variable-length arguments are applicable.
- Java evaluates argument expressions from left to right.

---

## 11. Pass-by-Value in Java

Java always uses pass-by-value.

When a method is called, the value of each argument
is copied into its corresponding parameter.

The copied value can be:

- A primitive value.
- A reference value.

Java does not use pass-by-reference for method arguments.

### 11.1 Passing Primitive Values

```java
public class PassByValue {

    static void changeNumber(int number) {

        number = 100;

        System.out.println("Inside method: " + number);
    }

    public static void main(String[] args) {

        int number = 10;

        System.out.println("Before: " + number);

        changeNumber(number);

        System.out.println("After: " + number);
    }
}
```

### Output

```text
Before: 10
Inside method: 100
After: 10
```

### Explanation

The original variable and method parameter are
separate variables.

Changing the parameter does not change the original
variable.

```mermaid
flowchart LR
    A["Caller variable: number = 10"]
    A -->|Copy value| B["Parameter: number = 10"]
    B --> C["Parameter becomes 100"]
    A --> D["Original remains 10"]
```

### 11.2 Swapping Primitive Values

```java
static void swap(int a, int b) {

    int temp = a;

    a = b;
    b = temp;

    System.out.println("Inside: " + a + " " + b);
}
```

```java
int a = 10;
int b = 20;

System.out.println("Before: " + a + " " + b);

swap(a, b);

System.out.println("After: " + a + " " + b);
```

### Output

```text
Before: 10 20
Inside: 20 10
After: 10 20
```

Swapping the copied values does not swap the
caller's variables.

### 11.3 Passing Reference Values

When an object is passed to a method, Java copies
the reference value.

Both reference variables can refer to the same object.

```java
public class ReferenceExample {

    static void modify(int[] numbers) {

        numbers[0] = 100;
    }

    public static void main(String[] args) {

        int[] numbers = {10, 20, 30};

        modify(numbers);

        System.out.println(numbers[0]);
    }
}
```

### Output

```text
100
```

### Explanation

The array object is not copied.

Only the reference value is copied.

Both references initially refer to the same array.
Therefore, modifying the array through the copied
reference changes the shared array object.

```mermaid
flowchart TD
    A[Caller reference]
    B[Method parameter reference]
    C["Shared array: 100, 20, 30"]
    A --> C
    B --> C
```

### 11.4 Reassigning a Reference Parameter

```java
static void replace(int[] numbers) {

    numbers = new int[]{100, 200, 300};
}
```

```java
int[] numbers = {10, 20, 30};

replace(numbers);

System.out.println(numbers[0]);
```

### Output

```text
10
```

Reassigning the method parameter does not reassign
the caller's reference variable.

### 11.5 Passing Strings

```java
static void changeName(String name) {

    name = "Java";

    System.out.println("Inside: " + name);
}
```

```java
String name = "Python";

changeName(name);

System.out.println("Outside: " + name);
```

### Output

```text
Inside: Java
Outside: Python
```

Strings are immutable in Java.

Reassigning the parameter changes only the local
reference variable.

### 11.6 Returning a Modified Value

To update the original variable, return the new value
and assign it in the caller.

```java
static int changeNumber(int number) {

    return 100;
}
```

```java
int number = 10;

number = changeNumber(number);

System.out.println(number);
```

### Output

```text
100
```

### Summary

| Operation | Effect on Caller |
|---|---|
| Modify primitive parameter | Original variable unchanged |
| Reassign reference parameter | Original reference unchanged |
| Modify shared mutable object | Object modification is visible |
| Reassign String parameter | Original reference unchanged |
| Return and assign new value | Caller variable can be updated |

> Java always passes argument values by value, including
> reference values.

---

## 12. Variable Scope and Lifetime

### 12.1 Scope

Scope defines the region of a program where a variable
can be accessed by its name.

### 12.2 Lifetime

Lifetime refers to the period during execution for
which a variable exists.

Scope and lifetime are related but different concepts.

### Types of Variables

```mermaid
flowchart TD
    A[Java Variables]
    A --> B[Local Variables]
    A --> C[Parameter Variables]
    A --> D[Instance Variables]
    A --> E[Static Variables]
    B --> F[Method Scope]
    B --> G[Block Scope]
```

### 12.3 Local Variables

Variables declared inside a method or block are
called local variables.

```java
static void display() {

    int number = 10;

    System.out.println(number);
}
```

The variable cannot be accessed directly outside
its scope.

```java
static void first() {

    int number = 10;
}

static void second() {

    // Compilation error

    System.out.println(number);
}
```

Local variables must be definitely assigned before use.

```java
static void test() {

    int number;

    // Compilation error

    System.out.println(number);
}
```

### 12.4 Parameter Variables

Parameters act as local variables within the method.

```java
static void display(int number) {

    System.out.println(number);
}
```

Each invocation receives its own parameter variables.

### 12.5 Block Scope

A variable declared inside a block is accessible
only within its permitted scope.

```java
static void check() {

    if (true) {

        int number = 10;

        System.out.println(number);
    }

    // Compilation error

    // System.out.println(number);
}
```

### 12.6 Loop Scope

```java
for (int i = 0; i < 5; i++) {

    System.out.println(i);
}
```

The variable `i` cannot be accessed outside the loop
statement.

### 12.7 Instance Variables

Instance variables belong to individual objects.

```java
class Student {

    int marks = 90;

    void display() {

        System.out.println(marks);
    }
}
```

Each Student object has its own instance field.

### 12.8 Static Variables

Static variables belong to the class rather than
individual instances.

```java
class Student {

    static String college = "GLA University";

    static void display() {

        System.out.println(college);
    }
}
```

### 12.9 Variable Shadowing

A local variable or parameter can hide a field
with the same name.

```java
class Student {

    String name = "Default";

    void setName(String name) {

        this.name = name;
    }
}
```

Here:

- `name` refers to the method parameter.
- `this.name` refers to the instance field.

### Comparison

| Variable Type | Scope | Typical Lifetime |
|---|---|---|
| Local | Declaring method or block | During execution of its declaration's context |
| Parameter | Method body | During method invocation |
| Instance | According to member access rules | While the object exists |
| Static | According to member access rules | Associated with the loaded class |

An object referenced by a local variable can survive
after the method returns if it remains reachable elsewhere.

---

## 13. Static vs Instance Methods

### 13.1 Static Methods

A static method belongs to the class.

It can be invoked without creating an object.

```java
class Calculator {

    static int add(int a, int b) {

        return a + b;
    }
}
```

Calling:

```java
int result = Calculator.add(10, 20);
```

### Characteristics

- Associated with the class.
- Can directly access static members.
- Cannot directly access instance members without
  an object reference.
- Cannot use `this` or `super` in a static context.
- Commonly used for utility operations.

### 13.2 Instance Methods

An instance method operates in the context of an object.

```java
class Student {

    String name = "Meenakshi";

    void display() {

        System.out.println(name);
    }
}
```

Calling:

```java
Student student = new Student();

student.display();
```

### Characteristics

- Invoked on an object.
- Can access instance and static members.
- Can use the `this` keyword.
- Can participate in runtime polymorphism through
  method overriding.

### 13.3 Static vs Instance Methods

| Feature | Static Method | Instance Method |
|---|---|---|
| Associated with | Class | Object |
| Object required for normal invocation | No | Yes |
| Access static members | Yes | Yes |
| Direct access to instance members | No | Yes |
| Use `this` | No | Yes |
| Runtime overriding | No | Yes, when permitted |
| Common usage | Utility operations | Object-specific behavior |

### 13.4 Calling an Instance Method from a Static Method

Incorrect:

```java
class Demo {

    void greet() {

        System.out.println("Hello");
    }

    public static void main(String[] args) {

        // Compilation error

        greet();
    }
}
```

Correct:

```java
class Demo {

    void greet() {

        System.out.println("Hello");
    }

    public static void main(String[] args) {

        Demo obj = new Demo();

        obj.greet();
    }
}
```

### 13.5 Understanding the Main Method

```java
public static void main(String[] args)
```

| Component | Meaning |
|---|---|
| `public` | Publicly accessible |
| `static` | Does not require an existing object |
| `void` | Returns no value |
| `main` | Entry-point method name |
| `String[] args` | Command-line arguments |

The traditional main method is widely used because
it is explicit and compatible with older Java versions.

### Java 25 Update

Java 25 supports compact source files and instance
main methods.

For example:

```java
void main() {

    System.out.println("Hello, Java 25!");
}
```

This simplified program can be used for introductory
Java learning.

However, the traditional class-based main method remains
useful for understanding class structure, static methods
and existing Java projects.

---

## 14. Method Signature

A method signature is used to identify a method
within a class or interface.

For ordinary non-generic methods, it consists of:

- Method name.
- Ordered parameter types.

Generic method signatures also involve type parameters
and the rules defined by the Java Language Specification.

### Example

```java
public static int add(int a, int b) {

    return a + b;
}
```

Signature:

```text
add(int, int)
```

### Not Part of an Ordinary Method Signature

- Return type.
- Parameter names.
- Access modifiers.
- Non-access modifiers.
- Method body.
- Throws clause.

### Example

```java
static int add(int a, int b) {

    return a + b;
}
```

```java
static int add(int x, int y) {

    return x + y;
}
```

Both have the same signature:

```text
add(int, int)
```

They cannot be declared together in the same class.

---

## 15. Method Overloading

Method overloading allows multiple methods with the
same name but different parameter lists.

It is commonly called compile-time polymorphism
or static polymorphism.

The compiler determines which overloaded method
is applicable to a particular invocation.

### 15.1 Overloading by Number of Parameters

```java
static int add(int a, int b) {

    return a + b;
}
```

```java
static int add(int a, int b, int c) {

    return a + b + c;
}
```

Calling:

```java
System.out.println(add(10, 20));
System.out.println(add(10, 20, 30));
```

### Output

```text
30
60
```

### 15.2 Overloading by Parameter Type

```java
static int add(int a, int b) {

    return a + b;
}
```

```java
static double add(double a, double b) {

    return a + b;
}
```

Calling:

```java
add(10, 20);

add(10.5, 20.5);
```

### 15.3 Overloading by Parameter Order

```java
static void display(String name, int age) {

    System.out.println(name + " " + age);
}
```

```java
static void display(int age, String name) {

    System.out.println(age + " " + name);
}
```

The ordered parameter types are different.

### 15.4 Invalid Overloading

Changing only the return type does not create
a valid overload.

```java
static int calculate(int a) {

    return a;
}
```

```java
// Compilation error

static double calculate(int a) {

    return a;
}
```

Both have the same method signature.

### 15.5 Type Promotion

Java can perform widening primitive conversions
when selecting applicable methods.

Common widening conversions include:

```text
byte  -> short -> int -> long -> float -> double

char  -> int   -> long -> float -> double
```

These are simplified widening paths. Java also
allows direct widening to compatible later types.

### Example

```java
static void display(int number) {

    System.out.println("int method");
}
```

```java
static void display(double number) {

    System.out.println("double method");
}
```

Calling:

```java
byte value = 10;

display(value);
```

### Output

```text
int method
```

The byte value can be widened to int.

### 15.6 Overload Resolution

Java generally considers applicable methods in phases:

1. Strict invocation without boxing or variable arity.
2. Loose invocation allowing boxing and unboxing.
3. Variable-arity invocation.

The compiler then selects the most specific applicable
method within the successful phase.

### Example

```java
static void show(long number) {

    System.out.println("long");
}
```

```java
static void show(Integer number) {

    System.out.println("Integer");
}
```

```java
show(10);
```

### Output

```text
long
```

Primitive widening is applicable before boxing
in this example.

### 15.7 Ambiguous Method Calls

```java
static void display(int a, double b) {

    System.out.println("First method");
}
```

```java
static void display(double a, int b) {

    System.out.println("Second method");
}
```

Calling:

```java
display(10, 20);
```

This causes a compilation error because neither
applicable method is more specific than the other.

### 15.8 Overloading vs Overriding

| Overloading | Overriding |
|---|---|
| Same name, different signatures | Compatible inherited method signature |
| Does not require inheritance | Requires an inheritance relationship |
| Overload selected at compile time | Instance implementation selected at runtime |
| Static methods can be overloaded | Static methods are hidden, not overridden |
| Return type alone cannot distinguish overloads | Compatible return type is required |

Method overriding will be studied in detail during OOP.

---

## 16. Variable-Length Arguments (VarArgs)

VarArgs allow a method to accept a variable number
of arguments.

Introduced in Java 5.

### Syntax

```java
returnType methodName(dataType... variableName) {

    // Method body
}
```

### Example

```java
static int sum(int... numbers) {

    int total = 0;

    for (int number : numbers) {

        total += number;
    }

    return total;
}
```

Calling:

```java
System.out.println(sum());

System.out.println(sum(10));

System.out.println(sum(10, 20));

System.out.println(sum(10, 20, 30, 40));
```

### Output

```text
0
10
30
100
```

### 16.1 Internal Representation

Inside the method, a VarArgs parameter is an array.

```java
static void display(int... numbers) {

    System.out.println(numbers.length);
}
```

```java
display(10, 20, 30);
```

### Output

```text
3
```

### 16.2 Passing an Existing Array

```java
int[] numbers = {10, 20, 30};

sum(numbers);
```

An existing compatible array can be passed directly.

### 16.3 VarArgs with Normal Parameters

```java
static void display(String name, int... marks) {

    System.out.println(name);

    for (int mark : marks) {

        System.out.println(mark);
    }
}
```

Calling:

```java
display("Student", 80, 90, 95);
```

### 16.4 Rules of VarArgs

- Only one VarArgs parameter is allowed per method.
- It must be the last parameter.
- It can accept zero or more arguments.
- Inside the method, it behaves as an array.
- An existing compatible array may be passed directly.

Incorrect:

```java
static void display(int... numbers, String name) {
}
```

Incorrect:

```java
static void display(int... a, int... b) {
}
```

### 16.5 VarArgs vs Array Parameters

| Array Parameter | VarArgs |
|---|---|
| `int[] numbers` | `int... numbers` |
| Usually requires an array argument | Accepts individual arguments or an array |
| Fixed-arity declaration | Variable-arity declaration |
| Array inside method | Array inside method |

These two declarations cannot coexist as overloads:

```java
static void display(int[] numbers) {
}
```

```java
static void display(int... numbers) {
}
```

They have the same method signature.

---

## 17. Call Stack and Method Execution

The call stack is a runtime mechanism used to manage
active method invocations.

It follows the LIFO principle.

LIFO stands for Last In, First Out.

### 17.1 Stack Frame

When a Java method is invoked, a new frame is created
in the executing thread's JVM stack.

A frame contains information such as:

- Local variables.
- Parameter values.
- Operand stack.
- Information required for method execution and return.

When a method completes, its frame is removed.

This describes the JVM execution model. Actual JVM
implementations may optimize execution internally.

### 17.2 Example

```java
public class CallStack {

    static void first() {

        System.out.println("First starts");

        second();

        System.out.println("First ends");
    }

    static void second() {

        System.out.println("Second starts");

        third();

        System.out.println("Second ends");
    }

    static void third() {

        System.out.println("Third executes");
    }

    public static void main(String[] args) {

        first();
    }
}
```

### Output

```text
First starts
Second starts
Third executes
Second ends
First ends
```

### 17.3 Execution Sequence

```mermaid
sequenceDiagram
    participant M as main()
    participant F as first()
    participant S as second()
    participant T as third()

    M->>F: Call first()
    F->>S: Call second()
    S->>T: Call third()
    T-->>S: Return
    S-->>F: Return
    F-->>M: Return
```

### 17.4 Stack at Maximum Depth

```text
+----------------------+
| third() frame        | <- Top
+----------------------+
| second() frame       |
+----------------------+
| first() frame        |
+----------------------+
| main() frame         |
+----------------------+
```

When `third()` completes, its frame is removed.

```text
+----------------------+
| second() frame       | <- Top
+----------------------+
| first() frame        |
+----------------------+
| main() frame         |
+----------------------+
```

### 17.5 Stack vs Heap

| JVM Stack | Heap |
|---|---|
| Associated with individual threads | Shared among threads |
| Contains method frames | Stores objects and arrays |
| Manages active method execution | Manages object storage |
| Frames removed when methods complete | Unreachable objects may be garbage collected |
| Excessive stack usage may cause StackOverflowError | Allocation failure may cause OutOfMemoryError |

A reference value may exist in a local variable while
the object it refers to is represented in the heap.

---

## 18. Recursion

Recursion is a technique in which a method calls itself
directly or indirectly to solve a problem.

A recursive solution typically reduces a problem into
smaller instances of the same problem.

### 18.1 Components of Recursion

Every terminating recursive algorithm requires:

1. A base case.
2. A recursive case.
3. Progress toward the base case.

### Base Case

The condition that stops further recursive calls.

### Recursive Case

The part that invokes the method again with
a smaller or simpler problem.

### General Structure

```java
static void recursiveMethod(int n) {

    if (n <= 0) {

        return;
    }

    recursiveMethod(n - 1);
}
```

### 18.2 Printing Numbers Using Recursion

```java
static void printNumbers(int n) {

    if (n <= 0) {

        return;
    }

    System.out.println(n);

    printNumbers(n - 1);
}
```

Calling:

```java
printNumbers(5);
```

### Output

```text
5
4
3
2
1
```

### 18.3 Factorial Using Recursion

Mathematical definition:

```text
n! = n × (n - 1)!

0! = 1
```

Implementation:

```java
static long factorial(int n) {

    if (n < 0 || n > 20) {

        throw new IllegalArgumentException(
            "Enter a number between 0 and 20"
        );
    }

    if (n == 0 || n == 1) {

        return 1;
    }

    return n * factorial(n - 1);
}
```

Calling:

```java
System.out.println(factorial(5));
```

### Output

```text
120
```

The upper limit prevents overflow of the long return type.

### Recursive Expansion

```text
factorial(5)
= 5 × factorial(4)
= 5 × 4 × factorial(3)
= 5 × 4 × 3 × factorial(2)
= 5 × 4 × 3 × 2 × factorial(1)
= 5 × 4 × 3 × 2 × 1
= 120
```

### Recursive Call Stack

```mermaid
flowchart TD
    A["factorial(5)"]
    A --> B["factorial(4)"]
    B --> C["factorial(3)"]
    C --> D["factorial(2)"]
    D --> E["factorial(1)"]
    E --> F["Base case: return 1"]
```

### 18.4 Fibonacci Using Recursion

Mathematical definition:

```text
F(0) = 0
F(1) = 1

F(n) = F(n - 1) + F(n - 2)
```

Implementation:

```java
static long fibonacci(int n) {

    if (n < 0) {

        throw new IllegalArgumentException(
            "Negative input is not allowed"
        );
    }

    if (n <= 1) {

        return n;
    }

    return fibonacci(n - 1) + fibonacci(n - 2);
}
```

Calling:

```java
System.out.println(fibonacci(6));
```

### Output

```text
8
```

### Fibonacci Recursion Tree

```mermaid
flowchart TD
    A["fib(4)"]
    A --> B["fib(3)"]
    A --> C["fib(2)"]
    B --> D["fib(2)"]
    B --> E["fib(1)"]
    C --> F["fib(1)"]
    C --> G["fib(0)"]
    D --> H["fib(1)"]
    D --> I["fib(0)"]
```

The naive recursive Fibonacci algorithm performs
repeated calculations.

Its running time grows exponentially.

This can be improved using memoization or
dynamic programming.

Use small inputs for this demonstration. Large inputs
are computationally expensive, and sufficiently large
Fibonacci values exceed the long range.

### 18.5 Types of Recursion

#### Direct Recursion

A method directly calls itself.

```java
static void count(int n) {

    if (n <= 0) {
        return;
    }

    count(n - 1);
}
```

#### Indirect Recursion

A method calls another method that eventually
calls the original method.

```java
static void first(int n) {

    if (n <= 0) {
        return;
    }

    second(n - 1);
}
```

```java
static void second(int n) {

    if (n <= 0) {
        return;
    }

    first(n - 1);
}
```

#### Tail Recursion

The recursive call is the final operation of the method.

```java
static void countDown(int n) {

    if (n <= 0) {
        return;
    }

    System.out.println(n);

    countDown(n - 1);
}
```

Java does not guarantee tail-call optimization.

Even tail-recursive methods can cause StackOverflowError.

### 18.6 StackOverflowError

Excessive recursive calls may exhaust the available
thread stack.

```java
static void infiniteRecursion() {

    infiniteRecursion();
}
```

This method has no terminating base case.

Do not execute it as part of normal practice programs.

### 18.7 Recursion vs Iteration

| Recursion | Iteration |
|---|---|
| Uses method calls | Uses loops |
| Requires termination conditions | Requires loop termination |
| May consume additional stack space | Often uses constant auxiliary space |
| Useful for recursive problem structures | Useful for straightforward repetition |
| Can cause stack overflow | Can cause infinite loops |

### Common Applications of Recursion

- Factorial.
- Fibonacci.
- Binary search.
- Tree traversal.
- Graph traversal.
- Backtracking.
- Divide-and-conquer algorithms.
- Merge sort.
- Quick sort.

Advanced recursion and backtracking will be covered
during Data Structures and Algorithms.

---

## 19. Generic Methods

Generics allow methods to operate with different
reference types while maintaining compile-time
type safety.

Introduced in Java 5.

### 19.1 Without Generics

```java
static void printInteger(Integer value) {

    System.out.println(value);
}
```

```java
static void printString(String value) {

    System.out.println(value);
}
```

Separate methods may be unnecessary when the
operation is identical.

### 19.2 Generic Method Syntax

```java
static <T> void display(T value) {

    System.out.println(value);
}
```

Here:

- `<T>` declares a type parameter.
- `T` represents a reference type.
- The type argument can often be inferred by the compiler.

### Example

```java
public class GenericMethods {

    static <T> void display(T value) {

        System.out.println(value);
    }

    public static void main(String[] args) {

        display(10);

        display("Java");

        display(3.14);

        display(true);
    }
}
```

### Output

```text
10
Java
3.14
true
```

Primitive arguments are boxed into compatible
wrapper objects in these calls.

### 19.3 Generic Method with Return Value

```java
static <T> T identity(T value) {

    return value;
}
```

Calling:

```java
String text = identity("Java");

Integer number = identity(100);
```

### 19.4 Multiple Type Parameters

```java
static <T, U> void displayPair(T first, U second) {

    System.out.println(first);

    System.out.println(second);
}
```

Calling:

```java
displayPair("Age", 20);
```

### 19.5 Bounded Type Parameters

A bounded type parameter restricts the types
that can be used.

```java
static <T extends Number> double toDouble(T value) {

    return value.doubleValue();
}
```

Calling:

```java
toDouble(10);

toDouble(20.5);
```

A String argument is not valid because String
does not extend Number.

### Advantages

- Code reusability.
- Compile-time type safety.
- Reduced unnecessary casting.
- Flexible method design.

> Generic classes, wildcards, type erasure and advanced
> bounds will be studied in the Generics chapter.

---

## 20. Modern Java Methods

This section introduces modern Java features related
to methods and behavior.

### 20.1 Lambda Expressions

Lambda expressions were introduced in Java 8.

A lambda expression provides a concise way to represent
behavior compatible with a functional interface.

A functional interface has one abstract method,
subject to the Java functional-interface rules.

### Example

```java
@FunctionalInterface
interface Operation {

    int calculate(int a, int b);
}
```

Using a lambda:

```java
Operation addition = (a, b) -> a + b;

System.out.println(addition.calculate(10, 20));
```

### Output

```text
30
```

### General Syntax

```java
(parameters) -> expression
```

Or:

```java
(parameters) -> {

    // Statements
}
```

A lambda is not an ordinary named method declaration.

### 20.2 Method References

Method references provide a concise way to refer to
existing methods or constructors.

Introduced in Java 8.

Syntax:

```java
ClassName::methodName
```

### Example

```java
import java.util.function.Consumer;

public class ModernMethods {

    public static void main(String[] args) {

        Consumer<String> printer = System.out::println;

        printer.accept("Hello, Java");
    }
}
```

### Output

```text
Hello, Java
```

### Types of Method References

| Type | Example |
|---|---|
| Static method reference | `Math::abs` |
| Bound instance method reference | `System.out::println` |
| Unbound instance method reference | `String::length` |
| Constructor reference | `ArrayList::new` |

The target functional interface determines the
required parameter and return types.

### 20.3 Default Methods in Interfaces

Introduced in Java 8.

Default methods allow interfaces to provide
method implementations.

```java
interface Greeting {

    default void greet() {

        System.out.println("Hello");
    }
}
```

### 20.4 Static Methods in Interfaces

Introduced in Java 8.

```java
interface Calculator {

    static int add(int a, int b) {

        return a + b;
    }
}
```

Calling:

```java
Calculator.add(10, 20);
```

### 20.5 Private Methods in Interfaces

Introduced in Java 9.

Private interface methods help reuse internal logic.

```java
interface Greeting {

    private void message() {

        System.out.println("Hello");
    }

    default void greet() {

        message();
    }
}
```

### Modern Java Feature Summary

| Feature | Java Version |
|---|---|
| Generic methods | Java 5 |
| VarArgs | Java 5 |
| Lambda expressions | Java 8 |
| Method references | Java 8 |
| Default interface methods | Java 8 |
| Static interface methods | Java 8 |
| Private interface methods | Java 9 |
| Compact source files and instance main methods | Java 25 |

> Interfaces, functional programming, Stream API and
> lambda expressions will be studied separately.

---

## 21. Time and Space Complexity

Complexity describes how an algorithm's resource
requirements grow with input size.

### 21.1 Time Complexity

Time complexity describes the growth of the number
of operations as input size increases.

### Constant Time — O(1)

```java
static int add(int a, int b) {

    return a + b;
}
```

The number of operations does not grow with
an input collection's size.

### Linear Time — O(n)

```java
static void printNumbers(int n) {

    for (int i = 1; i <= n; i++) {

        System.out.println(i);
    }
}
```

The loop executes n times.

### Quadratic Time — O(n²)

```java
static void printPairs(int n) {

    for (int i = 0; i < n; i++) {

        for (int j = 0; j < n; j++) {

            System.out.println(i + " " + j);
        }
    }
}
```

The inner operation executes n × n times.

These examples count algorithmic operations and
treat individual output operations as unit cost.

### 21.2 Auxiliary Space Complexity

Auxiliary space describes the additional working
memory used by an algorithm, excluding input storage.

### Iterative Factorial

```java
static long factorial(int n) {

    long result = 1;

    for (int i = 2; i <= n; i++) {

        result *= i;
    }

    return result;
}
```

Assuming valid input and fixed-width arithmetic:

- Time Complexity: O(n)
- Auxiliary Space Complexity: O(1)

### Recursive Factorial

```java
static long factorial(int n) {

    if (n <= 1) {

        return 1;
    }

    return n * factorial(n - 1);
}
```

Assuming non-negative input:

- Time Complexity: O(n)
- Auxiliary Space Complexity: O(n)

Recursive calls require additional stack frames.

### Complexity Comparison

| Algorithm | Time | Auxiliary Space |
|---|---|---|
| Addition | O(1) | O(1) |
| Linear traversal | O(n) | O(1) |
| Nested loops | O(n²) | O(1) |
| Iterative factorial | O(n) | O(1) |
| Recursive factorial | O(n) | O(n) |
| Naive recursive Fibonacci | O(2ⁿ) upper bound | O(n) |
| Iterative Fibonacci | O(n) | O(1) |

These are introductory asymptotic analyses.

Detailed complexity analysis will be covered during DSA.

---

## 22. Common Errors

### 22.1 Missing Return Statement

```java
static int add(int a, int b) {

    int result = a + b;
}
```

Correct:

```java
static int add(int a, int b) {

    return a + b;
}
```

### 22.2 Incorrect Return Type

```java
static int getName() {

    return "Java";
}
```

Correct:

```java
static String getName() {

    return "Java";
}
```

### 22.3 Incorrect Number of Arguments

```java
static int add(int a, int b) {

    return a + b;
}
```

Incorrect call:

```java
add(10);
```

Correct call:

```java
add(10, 20);
```

### 22.4 Incorrect Argument Type

```java
static void display(int number) {

    System.out.println(number);
}
```

Incorrect:

```java
display("Java");
```

### 22.5 Calling an Instance Method from Static Context

```java
class Demo {

    void greet() {
    }

    public static void main(String[] args) {

        // Compilation error

        greet();
    }
}
```

Create an object or make the method static
when appropriate.

### 22.6 Duplicate Method Signature

```java
static int add(int a, int b) {

    return a + b;
}
```

```java
static double add(int x, int y) {

    return x + y;
}
```

Changing only the return type or parameter names
does not create a valid overload.

### 22.7 Unreachable Code

```java
static int getNumber() {

    return 10;

    System.out.println("Hello");
}
```

### 22.8 Invalid VarArgs Declaration

```java
static void display(int... numbers, String name) {
}
```

The VarArgs parameter must be last.

### 22.9 Missing Recursive Base Case

```java
static void recurse() {

    recurse();
}
```

This can cause StackOverflowError.

### 22.10 Public Class and Filename Mismatch

Incorrect filename:

```text
MethodsDemo_basic.java
```

Class declaration:

```java
public class MethodsDemoBasic {
}
```

Correct filename:

```text
MethodsDemoBasic.java
```

In normal Java file-based compilation, the public
top-level class name must match its filename exactly.

### 22.11 Ignoring Pass-by-Value

```java
static void update(int number) {

    number = 100;
}
```

Calling this method does not change the caller's
primitive variable.

Return the updated value if the caller needs it.

---

## 23. Best Practices

### 23.1 Use Meaningful Method Names

Poor:

```java
static int calc(int a, int b) {

    return a + b;
}
```

Better:

```java
static int calculateSum(int a, int b) {

    return a + b;
}
```

### 23.2 Follow the Single Responsibility Principle

A method should ideally perform one clearly defined task.

Instead of combining unrelated responsibilities:

```java
processStudent();
```

Separate them when appropriate:

```java
readStudentData();

validateStudentData();

calculateGrade();

displayResult();
```

### 23.3 Prefer Returning Values for Computation

```java
static int calculateSquare(int number) {

    return number * number;
}
```

This is generally more reusable and easier to test
than printing the calculated result directly.

### 23.4 Validate Inputs

```java
static double divide(double a, double b) {

    if (b == 0) {

        throw new IllegalArgumentException(
            "Divisor must not be zero"
        );
    }

    return a / b;
}
```

### 23.5 Avoid Unnecessary Parameters

Only accept information that the method needs.

### 23.6 Avoid Excessively Large Methods

Break complex methods into smaller logical operations.

There is no universal maximum method length.
Readability and responsibility are more important.

### 23.7 Avoid Unnecessary Side Effects

A side effect is an observable change beyond
returning a value.

Examples include:

- Modifying a shared object.
- Updating a field.
- Printing output.
- Writing to a file.

Prefer predictable behavior where possible.

### 23.8 Use Appropriate Access Modifiers

Keep implementation details private when they
do not need to be exposed.

### 23.9 Document Important Methods

Java supports documentation comments using Javadoc.

```java
/**
 * Calculates the sum of two integers.
 *
 * @param a the first integer
 * @param b the second integer
 * @return the sum of a and b
 */
public static int add(int a, int b) {

    return a + b;
}
```

### 23.10 Test Edge Cases

For numerical methods, consider:

- Zero.
- Negative numbers.
- Minimum and maximum values.
- Overflow.
- Invalid input.

For reference parameters, consider:

- Null references.
- Empty strings.
- Empty arrays.
- Unexpected object state.

---

## 24. Interview Questions and Answers

### Q1. What is a method in Java?

A method is a named block of code associated with
a class or interface that performs a specific task.

### Q2. What is the difference between a parameter
and an argument?

A parameter is declared in a method definition.

An argument is an expression supplied during
method invocation.

### Q3. What is a method signature?

For ordinary non-generic methods, a signature
consists of the method name and ordered parameter types.

Generic methods have additional signature rules.

### Q4. Is the return type part of the method signature?

No.

### Q5. Can Java overload methods using only
different return types?

No. Their method signatures would be the same.

### Q6. Is Java pass-by-value or pass-by-reference?

Java is always pass-by-value.

For objects, the reference value is copied.

### Q7. Can a method modify an object passed to it?

Yes, if the object is mutable and the operation
permits modification.

The copied reference can refer to the same object.

### Q8. Can a method swap two primitive variables
belonging to its caller?

Not directly through ordinary primitive parameters.

The parameters contain copies of their values.

### Q9. What is a static method?

A method associated with a class rather than
a particular instance.

### Q10. Can a static method access instance variables?

Not directly without an object reference.

### Q11. Can an instance method access static members?

Yes, subject to normal access rules.

### Q12. Can static methods be overloaded?

Yes.

### Q13. Can static methods be overridden?

No. Static methods can be hidden by compatible
static declarations in subclasses.

### Q14. Can private methods be overridden?

No. Private methods are not inherited in the
way required for overriding.

### Q15. Can final methods be overridden?

No.

### Q16. Can a method return multiple values?

A method returns one value per normal value-returning
completion.

That value can be an object, array or record
containing multiple pieces of information.

### Q17. Can a void method contain a return statement?

Yes.

```java
return;
```

It cannot return a value.

### Q18. What is method overloading?

Declaring multiple methods with the same name
but different signatures.

### Q19. What is recursion?

A technique where a method calls itself directly
or indirectly to solve a problem.

### Q20. What is a base case?

A condition that terminates recursive execution.

### Q21. What is a stack frame?

A JVM execution structure associated with an
active method invocation.

### Q22. What causes StackOverflowError?

Excessive stack usage, often caused by very deep
or non-terminating recursion.

### Q23. What are VarArgs?

Variable-length arguments that allow a method
to accept a variable number of compatible arguments.

### Q24. Can a method have two VarArgs parameters?

No.

### Q25. Where must a VarArgs parameter appear?

At the end of the parameter list.

### Q26. Can the main method be overloaded?

Yes.

However, the Java launcher invokes a main method
that satisfies the applicable entry-point rules.

### Q27. Is main always required to be static?

No.

Java 25 supports instance main methods as part of
its expanded entry-point rules.

The traditional static main method remains supported.

### Q28. Can a method be declared inside another method?

An ordinary named method cannot be declared
directly inside another method.

Local classes and lambda expressions provide
other ways to define behavior within a method.

### Q29. What is a generic method?

A method that declares its own type parameters.

### Q30. What is the difference between return and print?

Return sends a value back to the caller.

Print displays information as an output side effect.

### Q31. What is the difference between scope and lifetime?

Scope determines where a variable name is accessible.

Lifetime describes when the variable exists
during execution.

### Q32. Does Java support tail-call optimization?

Java does not guarantee tail-call optimization.

### Q33. What is the difference between a constructor
and a method?

| Constructor | Method |
|---|---|
| Initializes a newly created object | Performs an operation |
| Has the class name | Has its own valid identifier |
| Has no return type | Declares a return type or void |
| Invoked during object construction | Invoked through a method call |
| Cannot be inherited | May be inherited |

### Q34. Does Java support default parameter values?

Java does not support ordinary default parameter
values in method declarations.

Method overloading can provide similar behavior.

### Q35. Does Java support named arguments?

Ordinary Java method invocation uses positional
arguments rather than named arguments.

---

## 25. Quick Revision

| Concept | Key Point |
|---|---|
| Method | Reusable block of behavior |
| Parameter | Variable declared in parameter list |
| Argument | Expression supplied during invocation |
| Return | Transfers control and optionally a value |
| Void | No returned value |
| Static method | Associated with class |
| Instance method | Operates in object context |
| Method signature | Name and parameter-type information |
| Overloading | Same name, different signatures |
| Pass-by-value | Copies argument values |
| Reference parameter | Receives a copied reference value |
| Scope | Region of name accessibility |
| Lifetime | Duration of existence |
| VarArgs | Variable number of arguments |
| Call stack | Manages active method invocations |
| Stack frame | Represents method execution state |
| Recursion | Direct or indirect self-invocation |
| Base case | Terminates recursion |
| Generic method | Declares type parameters |
| Lambda | Represents functional-interface behavior |
| Method reference | Refers to existing behavior |

### Important Rules to Remember

- Java always uses pass-by-value.
- Return type alone cannot distinguish overloaded methods.
- Static methods cannot directly access instance fields
  without an object reference.
- A void method does not return a value.
- Local variables must be definitely assigned before use.
- VarArgs must be the final parameter.
- Recursive algorithms require a terminating condition.
- Public top-level class names must match filenames
  in normal file-based Java compilation.
- Method names generally follow camelCase.
- Class names generally follow PascalCase.

---

## 26. Practical Implementation

The following files demonstrate the concepts covered
in this chapter.

```text
03-Methods/
├── images/
├── notes.md
├── MethodsDemoBasic.java
├── MethodsDemoArguments.java
├── PassByValue.java
├── VariableScope.java
├── StaticVsInstance.java
├── MethodOverloading.java
├── VarArgs.java
├── CallStack.java
├── Recursion.java
├── GenericMethods.java
├── ModernMethods.java
├── MethodPractice.java
└── practice.md
```

### File Responsibilities

| File | Concepts |
|---|---|
| MethodsDemoBasic.java | Declaration, invocation and return types |
| MethodsDemoArguments.java | Parameters and arguments |
| PassByValue.java | Primitive and reference values |
| VariableScope.java | Local, block and field scope |
| StaticVsInstance.java | Static and instance methods |
| MethodOverloading.java | Signatures, overloading and conversions |
| VarArgs.java | Variable-length arguments |
| CallStack.java | Nested calls and execution order |
| Recursion.java | Recursive algorithms |
| GenericMethods.java | Generic method fundamentals |
| ModernMethods.java | Lambdas and method references |
| MethodPractice.java | Combined programming exercises |
| practice.md | Coding problems and interview preparation |




## 27. References

### Official Documentation

1. [Dev.java — Classes and Objects](https://dev.java/learn/classes-objects/)

2. [Java SE 25 Language Specification — Classes](https://docs.oracle.com/javase/specs/jls/se25/html/jls-8.html)

3. [JLS 25 — Method Declarations](https://docs.oracle.com/javase/specs/jls/se25/html/jls-8.html#jls-8.4)

4. [JLS 25 — Method Signatures](https://docs.oracle.com/javase/specs/jls/se25/html/jls-8.html#jls-8.4.2)

5. [JLS 25 — Method Overloading](https://docs.oracle.com/javase/specs/jls/se25/html/jls-8.html#jls-8.4.9)

6. [JLS 25 — Method Invocation Expressions](https://docs.oracle.com/javase/specs/jls/se25/html/jls-15.html#jls-15.12)

7. [JLS 25 — Conversions and Contexts](https://docs.oracle.com/javase/specs/jls/se25/html/jls-5.html)

8. [JLS 25 — Scope of a Declaration](https://docs.oracle.com/javase/specs/jls/se25/html/jls-6.html#jls-6.3)

9. [Java Virtual Machine Specification — Frames](https://docs.oracle.com/javase/specs/jvms/se25/html/jvms-2.html#jvms-2.6)

10. [Java SE 25 API Documentation](https://docs.oracle.com/en/java/javase/25/docs/api/index.html)

11. [JEP 512 — Compact Source Files and Instance Main Methods](https://openjdk.org/jeps/512)

12. [Dev.java — Generics](https://dev.java/learn/generics/)

13. [Dev.java — Lambda Expressions](https://dev.java/learn/lambdas/)

### Books

- Head First Java, 3rd Edition —
  Kathy Sierra, Bert Bates and Trisha Gee.

- Core Java, Volume I — Fundamentals —
  Cay S. Horstmann.

- Effective Java, 3rd Edition —
  Joshua Bloch.

---

## Conclusion

Methods are one of the fundamental building blocks
of Java programming.

They provide code reusability, modularity, abstraction
and maintainability.

A strong understanding of methods is essential before
learning arrays, strings, object-oriented programming,
collections, recursion and advanced data structures
and algorithms.

---

**Module:** Core Java

**Chapter:** 03 — Methods

**Next Chapter:** 04 — Arrays

**Status:** Learning in Progress