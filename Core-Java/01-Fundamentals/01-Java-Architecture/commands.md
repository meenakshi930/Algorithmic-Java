Java Architecture — Command Reference
1. Directory Navigation (PowerShell)
Command	Meaning
cd E:\Algorithmic-Java	Navigate to the repository.
cd Core-Java/01-Fundamentals/01-Java-Architecture	Navigate to the Java Architecture folder.
cd ..	Move to the parent directory.
dir	Display files and folders.
Get-ChildItem -Name	Display only file and folder names.
pwd	Display the current working directory.


2. Java Installation Commands
Command	Meaning
java -version	Check the Java runtime version.
javac -version	Check the Java compiler version.
where.exe java	Find Java executables on PATH.
where.exe javac	Find Java compiler executables on PATH.
jshell	Launch Java's interactive programming environment.


3. Java Compilation and Execution
Compile source code
javac JavaExecutionDemo.java
The Java compiler checks for compilation errors and generates a .class file containing bytecode.
JavaExecutionDemo.java
         ↓ javac
JavaExecutionDemo.class
Execute a compiled class
java JavaExecutionDemo
Launches the JVM and executes the class, provided it is available on the classpath. Do not include the .class extension.
Specify the classpath explicitly
java -cp . JavaExecutionDemo
Part	Meaning
java	Java application launcher.
-cp	Classpath option.
.	Current working directory.
JavaExecutionDemo	Class containing the main method.


This command successfully executed the program after VS Code failed to locate the class.
Run a source file directly
java JavaExecutionDemo.java
Compiles and executes the source file using source-file mode without requiring a separate javac command. Available from Java 11 onwards.
4. Bytecode Inspection Commands
javap is the Java class-file disassembler.
javap JavaExecutionDemo
Displays information about the compiled class, including its constructors and methods.
javap -c JavaExecutionDemo
Displays JVM bytecode instructions.
Instruction	Meaning
getstatic	Access a static field.
ldc	Load a constant.
invokevirtual	Invoke an instance method using virtual dispatch.
invokestatic	Invoke a static method.
invokespecial	Invoke constructors and certain special methods.
return	Return from a void method.


javap -verbose JavaExecutionDemo
Displays detailed class-file information, including:
- Class-file version
- Constant pool
- Method descriptors
- Access flags
- Bytecode instructions
- Operand stack and local variable information
5. Git Commands
Command	Meaning
git status	Check the repository status.
git add JavaExecutionDemo.java	Stage the Java source file.
git add notes.md	Stage the Markdown notes file.
git add commands.md	Stage this command reference.
git add .	Stage changes within the current directory and its subdirectories.
"git commit -m ""message"""	Record staged changes with a descriptive message.
git push origin main	Push local commits on main to the remote main branch.
git diff	Display unstaged changes to tracked files.
git log --oneline	Display a compact commit history.


Do not commit generated .class files. Keep them excluded using .gitignore.

6. Complete Command Sequence
# Navigate to directory
cd E:\Algorithmic-Java
cd Core-Java/01-Fundamentals/01-Java-Architecture

# Check files
Get-ChildItem -Name

# Check Java installation
java -version
javac -version
where.exe java
where.exe javac

# Compile source code
javac JavaExecutionDemo.java

# Execute compiled class
java -cp . JavaExecutionDemo

# Inspect compiled class
javap JavaExecutionDemo

# Inspect bytecode
javap -c JavaExecutionDemo

# Detailed class-file information
javap -verbose JavaExecutionDemo

# Push source code and command reference to GitHub
git status
git add JavaExecutionDemo.java commands.md
git commit -m "feat: demonstrate Java runtime and execution architecture"
git push origin main
7. Quick Interview Revision
Command or option	Remember
javac	Compile source code.
java	Launch a Java application.
javap	Inspect compiled classes.
jshell	Experiment interactively.
-cp	Specify the classpath for java.
-c	Disassemble bytecode with javap.
-verbose	Display detailed class information with javap.