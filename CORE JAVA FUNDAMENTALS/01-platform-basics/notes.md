# Java Platform Basics

## JDK, JRE and JVM
- **JVM (Java Virtual Machine):** Executes Java bytecode. It provides runtime services such as class loading, verification, memory management and garbage collection.
- **JRE (Java Runtime Environment):** Conceptually includes the JVM and libraries needed to run Java applications.
- **JDK (Java Development Kit):** Includes development tools such as `javac`, plus the runtime components and libraries.

A useful relationship is: **JDK ⊃ JRE ⊃ JVM** (a conceptual view; modern JDK distributions may package runtime components differently).

## Compilation and execution
1. Write source code in a `.java` file.
2. `javac Hello.java` compiles source into bytecode in `Hello.class`.
3. The class loader loads required classes.
4. The bytecode verifier checks bytecode safety/validity.
5. The execution engine interprets bytecode and may use the JIT compiler to compile frequently executed code into native machine code.
6. Runtime memory areas and garbage collection support execution.

## JVM architecture at a glance
- **Class Loader Subsystem:** Loads, links and initializes classes.
- **Runtime Data Areas:** Heap, Java stacks, method area/metaspace, PC registers and native method stacks.
- **Execution Engine:** Interpreter, JIT compiler and garbage collector.
- **JNI / Native Libraries:** Allow Java code to interact with native code when required.

## Key distinction
Java is commonly described as platform independent because compiled bytecode can run on any compatible JVM. The JVM implementation itself is platform-specific.
