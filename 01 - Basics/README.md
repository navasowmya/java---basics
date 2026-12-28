1. Java Introduction
Java is a high‑level, class‑based, object‑oriented programming language used for web, desktop, and enterprise applications. It follows the Write Once, Run Anywhere (WORA) principle, meaning Java programs can run on any system that has a JVM. 

Key Features

1.Platform‑independent (because of JVM)

2.Object‑oriented (supports classes, objects, inheritance, polymorphism)

3.Secure & robust (strong memory management, exception handling)

2. Hello World Program

public class HelloWorld {
    public static void main(String[] args) {
        System.out.println("Hello, World");
    }
}

Explanation:

class HelloWorld → Defines the class

main() → Program execution starts here

System.out.println() → Prints output to the screen 

Flow (Text Form):
1.Start

2.Load class

3.Execute main()

4.Print “Hello, World”

5.End

3. Variables

Definition
A variable is a memory location used to store data. Java requires a datatype for every variable. 

Example

int age = 20;
double salary = 50000.50;
String name = "Arun";

Flow:
1.Declare variable

2.Assign value

3.Use variable

4.End

4. Input / Output

Definition
Input: Taking data from the user

Output: Displaying data on the screen
Java uses Scanner for input and System.out.println() for output. 

Example
import java.util.Scanner;
Scanner sc = new Scanner(System.in);
System.out.print("Enter number: ");
int n = sc.nextInt();
System.out.println("You entered: " + n);

Flow:
1.Ask for input

2.Read input

3.Process

4.Display output

5. JVM, JRE, JDK
JVM (Java Virtual Machine)
The JVM executes Java bytecode. It loads classes, verifies bytecode, manages memory, and performs garbage collection. 

JRE (Java Runtime Environment)
Provides everything needed to run Java applications — includes JVM + core libraries. (Standalone JRE discontinued after Java 11.) 

JDK (Java Development Kit)
Used to develop Java applications. Includes JRE + tools like:

1.javac (compiler)

2.java (launcher)

3.jdb (debugger)

4.jar (packager)

JVM Execution Flow:
1.Write code (.java)

2.Compile → bytecode (.class)

3.JVM loads bytecode

4.JVM converts to machine code

5.Program runs

