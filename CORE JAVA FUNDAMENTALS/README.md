# Java Platform Basics — HCL Preparation

A structured Java revision repository covering the HCL Java fundamentals syllabus.

## Contents
- `01-platform-basics/` — JVM, JRE, JDK, compilation and execution
- `02-language-fundamentals/` — data types, variables, operators, arrays, casting
- `03-control-flow/` — conditions, loops, break and continue
- `04-oop/` — classes, constructors, access modifiers, packages, inheritance, polymorphism, interfaces and abstract classes
- `05-exception-handling/` — try/catch/finally, throw/throws, custom and checked exceptions
- `06-collections/` — List, Set, Map, Queue, iteration, ordering and collection selection
- `07-generics/` — generic classes/methods, bounds, wildcards and try-with-resources
- `08-memory-management/` — stack, heap, garbage collection and common pitfalls
- `09-ai-integration/` — responsible use of AI coding assistants
- `10-coding-exercises/` — integrated practice programs

## Run the examples
Requires a JDK (Java 17+ recommended).

```bash
javac path/to/FileName.java
java -cp path/to FileName
```

For files declaring a package, compile from the project root with `javac -d out path/to/FileName.java`, then run with `java -cp out package.name.ClassName`.

Most examples are standalone and intentionally use small, readable programs. Try predicting the output before running them.

## Suggested Git workflow
```bash
git init
git add .
git commit -m "Add Java platform fundamentals notes and examples"
git branch -M main
git remote add origin <your-repository-url>
git push -u origin main
```

## Learning rule
For every topic: read the note, run the example, modify one thing, and explain the concept in your own words. This repository is a revision aid, not a substitute for understanding the code.
