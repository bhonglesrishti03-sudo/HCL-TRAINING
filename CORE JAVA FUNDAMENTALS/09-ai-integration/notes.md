# AI Integration and Coding Assistants

AI coding assistants (for example GitHub Copilot) can help generate repetitive boilerplate such as POJOs, constructors, getters/setters, tests and documentation.

## A safe workflow
1. Give a focused prompt with the language version, expected behaviour and constraints.
2. Ask for a small, reviewable change rather than an entire application at once.
3. Read every generated line; verify correctness, edge cases, security and style.
4. Compile and run tests. Add tests for boundary cases.
5. Never paste secrets, API keys, credentials, private customer data or proprietary code into an unapproved tool.
6. Treat generated dependencies and code as suggestions; check licences, dependency health and security.

## Example prompt
"Generate a Java 17 immutable `Employee` class with `id`, `name` and `salary`, constructor validation, getters, and a readable `toString`. Do not use external libraries. Explain the validation decisions."

AI output is a draft, not proof of correctness. The developer remains responsible for the code.
