# Language Fundamentals

## Data types
Java has 8 primitive types:
- Integral: `byte`, `short`, `int`, `long`
- Floating point: `float`, `double`
- Character: `char`
- Boolean: `boolean`

Reference types include arrays, classes, interfaces, enums and `String`. A variable of a reference type stores a reference to an object, not the object itself.

## Variables and constants
- Local variables are declared inside methods/blocks and must be initialized before use.
- Instance variables belong to an object.
- Static variables belong to the class.
- Use `final` for a value that should not be reassigned. A `static final` field is commonly used for a class constant.

## Arrays
Arrays have a fixed length and store elements of one declared type. Indexing starts at zero. Use `.length` to get the size.

## Operators
Arithmetic (`+ - * / %`), relational (`== != < > <= >=`), logical (`&& || !`), assignment (`= +=`), unary (`++ --`) and bitwise operators.

For objects, `==` compares references; use `.equals()` when you want logical equality (depending on the class implementation).

## Type casting
- Widening conversions (for example `int` to `long`) are generally automatic.
- Narrowing conversions (for example `double` to `int`) require an explicit cast and may lose information.
- Casting a reference down the inheritance hierarchy may fail at runtime if the object is not of the target type.
