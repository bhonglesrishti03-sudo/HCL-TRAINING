# Exception Handling

## Exception hierarchy
`Throwable` is the root. Its major branches are `Error` and `Exception`.
- `Error` generally represents serious JVM/system problems that applications are not expected to handle routinely.
- Checked exceptions (subclasses of `Exception` excluding `RuntimeException`) must be caught or declared.
- Unchecked exceptions include `RuntimeException` subclasses; the compiler does not require handling them.

## Keywords
- `try`: code that may fail.
- `catch`: handles a matching exception.
- `finally`: cleanup block that normally runs whether or not an exception occurs.
- `throw`: explicitly throws an exception object.
- `throws`: declares possible exceptions in a method signature.

## Custom exceptions
Create a class extending `Exception` for a checked exception or `RuntimeException` for an unchecked one. Choose based on whether callers are expected to recover and handle the condition.

## Try-with-resources
Use it for resources implementing `AutoCloseable` (for example streams). Resources are closed automatically, including when an exception occurs.
