2.1 Operators
Java operators perform operations on variables and values. For example, in a + b, + is the operator, and a and b are its operands.
- Unary operators take one operand, as in ++a.
- Binary operators take two operands, as in a + b.
- The ternary operator takes three operands, as in condition ? x : y.
Precedence determines how operators of different priorities are grouped. For example, 2 + 3 * 4 groups as 2 + (3 * 4) and gives 14. Associativity determines grouping when operators have the same precedence. For example, 10 - 3 - 2 groups as (10 - 3) - 2. Use parentheses to make the intended grouping clear.
1. Arithmetic Operators
Operator	Meaning	Example
+	Addition	10 + 3 → 13
-	Subtraction	10 - 3 → 7
*	Multiplication	10 * 3 → 30
/	Division	10 / 3 → 3
%	Remainder	10 % 3 → 1


Integer division truncates toward zero. Use a floating-point operand for a decimal result, as in 10.0 / 3. The + operator also joins strings, as in "Score: " + 10.
2. Unary Operators
Operator	Meaning	Example
+	Unary plus	+a
-	Negates a numeric value	-a
++	Increments a variable by 1	++a, a++
--	Decrements a variable by 1	--a, a--
!	Reverses a boolean value	!true → false
~	Flips every bit of an integer	~5 → -6


Prefix (++a, --a) updates the variable and yields the new value. Postfix (a++, a--) updates the variable and yields its original value. Starting with a = 10 independently in each example, ++a yields 11 and a++ yields 10. Both leave a equal to 11.
3. Assignment Operators
Operator	Meaning	Example
=	Assign	a = 10
+=	Add and assign	a += 3
-=	Subtract and assign	a -= 3
*=	Multiply and assign	a *= 3
/=	Divide and assign	a /= 3
%=	Take the remainder and assign	a %= 3
&=	AND and assign	a &= 3
<code>|=</code>	OR and assign	<code>a |= 3</code>
^=	XOR and assign	a ^= 3
<<=	Left shift and assign	a <<= 1
>>=	Signed right shift and assign	a >>= 1
>>>=	Unsigned right shift and assign	a >>>= 1


The right-hand side can be a literal, a variable, or an expression, as in a = b + 3. Assignment is right-associative, so a = b = 5 groups as a = (b = 5) and assigns 5 to both variables.
4. Relational and Equality Operators
These operators return a boolean and are commonly used in if statements and loops.
Operator	Meaning	Example
>	Greater than	a > b
<	Less than	a < b
>=	Greater than or equal to	a >= b
<=	Less than or equal to	a <= b
==	Equal to	a == b
!=	Not equal to	a != b


5. Logical Operators
Operator	Meaning	Evaluation
&&	Logical AND	Skips the right operand if the left operand is false
<code>||</code>	Logical OR	Skips the right operand if the left operand is true
!	Logical NOT	Reverses a single boolean value


&& and || short-circuit when the left operand already determines the result. If a and b are integers, use boolean comparisons such as (a > 0) && (b > 0).
6. Ternary Operator
The conditional operator ?: chooses a value based on a boolean condition. Java evaluates only the selected branch.
int max = (a > b) ? a : b;

If a > b is true, the expression yields a. Otherwise, it yields b.
7. Bitwise and Shift Operators
Bitwise operators work on the individual bits of integer values. Shift operators move those bits left or right.
Operator	Meaning	Example
&	Bitwise AND	5 & 3 → 1
<code>|</code>	Bitwise OR	<code>5 | 3</code> → 7
^	Bitwise XOR	5 ^ 3 → 6
~	Bitwise complement	~5 → -6
<<	Left shift, filling from the right with zeros	5 << 1 → 10
>>	Signed right shift, filling from the left with the sign bit	-8 >> 1 → -4
>>>	Unsigned right shift, filling from the left with zeros	-8 >>> 1 → 2147483644


With boolean operands, &, |, and ^ perform boolean AND, OR, and XOR and evaluate both operands.
8. instanceof Operator
instanceof checks whether an object can be treated as a specified class or interface. It returns false when the reference is null.
Object value = "Java";
boolean isString = value instanceof String; // true

Common Mistakes to Avoid
- Use = for assignment and == for an equality check.
- Use .equals() to compare string contents. For object references, == checks whether both refer to the same object or both are null.
- Use a suitable tolerance when checking whether calculated floating-point values are approximately equal.
- Use parentheses when an expression’s grouping could be unclear.
- Trace prefix and postfix operations separately. Check both the value the expression yields and the value stored in the variable afterward.