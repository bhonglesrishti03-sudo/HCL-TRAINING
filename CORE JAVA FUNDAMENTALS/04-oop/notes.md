# Object-Oriented Programming

## Classes and objects
A class defines state (fields) and behaviour (methods). An object is an instance of a class. A constructor initializes a new object and has the same name as the class, with no return type.

## `this` and `super`
- `this` refers to the current object; it can call another constructor using `this(...)`.
- `super` refers to the parent-class portion; it can call a parent constructor or overridden method using `super(...)` / `super.method()`.

## Access modifiers
- `private`: within the declaring class.
- package-private (no modifier): within the same package.
- `protected`: same package and subclasses (subject to Java access rules).
- `public`: accessible wherever the class/member is visible.

## Inheritance and polymorphism
Inheritance models an **is-a** relationship using `extends`. Java classes have single inheritance, while a class can implement multiple interfaces.
- **Overloading:** same method name with different parameter lists; resolved at compile time.
- **Overriding:** subclass supplies a compatible implementation of an inherited instance method; dynamic dispatch selects the implementation at runtime.
- **Runtime polymorphism:** a parent reference can refer to a child object.

## Abstract classes and interfaces
- An abstract class can contain state, constructors, concrete and abstract methods. It cannot be instantiated.
- An interface defines a contract. It can contain abstract methods, constants, and (since Java 8) default/static methods; newer Java versions also support private helper methods.
- Use an interface for capabilities/contracts that unrelated classes may share. Use an abstract class when related classes share state or implementation.
