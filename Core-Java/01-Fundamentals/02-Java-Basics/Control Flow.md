Conditional Statements --> Decision Making in Java 

Decision-making statements in Java control the flow of a program by selecting which block of code to execute based on specified conditions.

Use boolean expressions to evaluate conditions in if and if-else statements.
Support single, multiple, and nested conditional checks.

Types of Decision-Making Statements:
1. if Statement:

The if statement is the simplest decision-making statement. It executes a block of code only if a given condition is true
ex: 
        int i = 10;
        if (i < 15){
            System.out.println("Condition is True");
        }
as 10 is less than 15 so condition is true
Note: If curly braces {} are omitted, only the next line after if is considered part of the block.

_*Execution Flow*_:

Condition is evaluated.
If the condition is true, the if block executes.
If the condition is false, the block is skipped.
Program continues with the next statement.

2. if-else Statement:

The if-else statement allows you to execute one block if the condition is true and another block if it is false.
 int i = 10;
        if (i < 15)
            System.out.println("i is smaller than 15");
        else
            System.out.println("i is greater than 15");
    output : i is smaller than 15

_*Execution Flow*_:

Condition is evaluated.
If true, the if block executes.
If false, the else block executes.
Program proceeds to the next statement.

3. Nested-if Statement:

A nested-if is an if statement inside another if statement. It is useful when a second condition depends on the first.

 int i = 10;

        // Outer if statement
        if (i < 15){
            System.out.println("i is smaller than 15");

            // Nested if statement
            if (i == 10){
                System.out.println("i is exactly 10");
            }
        }
output : i is smaller than 15
         i is exactly 10

     
_*Execution Flow*_:

Outer if condition is evaluated first.
If the outer condition is true, the inner if condition is checked.
If the inner condition is also true, its block executes.
Program continues after the nested structure.