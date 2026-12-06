# Generics and Resource Management

## Generics
Generics provide compile-time type safety and reduce explicit casting.
- Generic class: `class Box<T> { ... }`
- Generic method: `<T> void print(T value)`.
- Bounded type parameter: `<T extends Number>` restricts `T` to `Number` or its subclasses.
- `? extends T` is an upper-bounded wildcard: useful when reading values as `T`.
- `? super T` is a lower-bounded wildcard: useful when adding `T` values.
- PECS: **Producer Extends, Consumer Super**.

Java generics use type erasure. Generic type arguments are generally not available as runtime types in the same way as ordinary classes.

## Try-with-resources
A resource declared in the try header is closed automatically. Prefer this over manually closing streams in `finally`.
