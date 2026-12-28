CONTROL FLOW – THEORY

Control Flow determines how a Java program makes decisions and repeats actions. It controls the order in which statements are executed.

1. Conditional Statements
Conditional statements allow your program to choose different paths based on conditions.

if
Used when you want to execute a block only if a condition is true.

else
Executes when the if condition is false.

Example:
if (age > 18) 
System.out.println("Adult");
else 
System.out.println("Minor");

else if
Used when you have multiple conditions to check.

Example:
if (mark >= 90) 
System.out.println("A");
else if (mark >= 75) 
System.out.println("B");

Why it is used
Decision making

Validations

Comparing values

Executing different logic based on input

2. Switch Case
Switch is used when you want to compare a variable with multiple fixed values.

Why it is used
Cleaner than multiple else if

Best for menu-driven programs

Works well with integers, characters, strings

Example:
switch(day) { 
case 1 
 System.out.println("Monday"); 
}

3. Loops
Loops allow repeating a block of code multiple times.

Types of Loops
for loop
Used when number of iterations is known.
Example:
for(int i=1;i<=3;i++) 
System.out.println(i);

while loop
Repeats as long as the condition is true.
Example:
while(x < 5) 
System.out.println(x++);

do-while loop
Executes at least once before checking condition.
Example:
do System.out.println(n); 
while(n < 3);

Why loops are used
Repeating tasks

Processing lists

Counting

Validating until correct input

4. Control Flow Importance
1.Control flow helps you build:

2.Decision-based programs

3.Repetitive logic

Real-world applications

1.Error-checking systems

2.Menu-driven applications

3.It is the foundation for:

Functions

1.Arrays

2.Strings

3.OOP

4.Collections

