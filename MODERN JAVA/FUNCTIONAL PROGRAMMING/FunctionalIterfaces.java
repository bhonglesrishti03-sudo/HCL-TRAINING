package FUNCTIONALINTERFACE;
import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;
import java.util.function.Function;
import java.util.function.Consumer;
import java.util.function.Supplier;
import java.util.Random;

public class Lambda {
    public static void main(String[] args) {
        Greeting g = () -> {
            System.out.println("Hello!");
        };
        g.sayHello();

        //Type 1
        Message m = () -> {
            System.out.println("Hello Java");
        };
        m.display();
        //here the parenthesis is empty because the original abstract method display() takes no parameters.


        //Type 2
        Square s = (n) -> {
            return n * n;
        };
        System.out.println(s.calculate(5));

        //If there's only one parameter, you can omit the parentheses.
        //Square s = n -> n * n;
        //
        //
        //This is equivalent to the longer version.

        //Type 3
        Addition obj = (a, b) -> a + b;

        System.out.println(obj.add(10, 20));

        //Type 4
        Calculator c = (a, b) -> {
            int sum = a + b;
            return sum;
        };

        System.out.println(c.calculate(5, 10));
        //If the body is a block {}, Java requires you to explicitly return a value if the functional interface's method has a non-void return type.

        //Lambda with void return type
        Printer p = message -> System.out.println(message);

        p.print("Learning Lambda");

        //Lambda with multiple statements
        Student s1 = () -> {
            String name = "Srishti";
            int age = 21;

            System.out.println(name);
            System.out.println(age);
        };

        s1.showDetails();

         //Java provides ready-made functional interfaces in the java.util.function package. Instead of creating your own interface for every situation, we can use these.
        //Predicate
        //Input → Boolean
        // Test a condition

        //Function
        //Input → Output
        // Transform a value

        //Consumer
        //Input → No output
        // Consume or use a value

        //Supplier
        //No input → Output
        // Supply a value

        // Ex: 1 Predicate function
        //A Predicate takes one input and returns a boolean (true or false).
        //
        //It is used for testing conditions and filtering data.

        //Method	Purpose
        //test()	Evaluate the condition
        //and()	    Combine two conditions using AND
        //or()	    Combine two conditions using OR
        //negate()	Reverse the condition

        Predicate<Integer> isEven = n -> n % 2 == 0;
        System.out.println(isEven.test(10));
        System.out.println(isEven.test(15));


        //Ex: 2
        //Student Eligibility
        Predicate<Double> eligibility = percentage -> percentage >= 60;
        System.out.println(eligibility.test(71.4));

        //Ex 3 :
        Predicate<Integer>p1 = n -> n > 10;
        Predicate<Integer>p2 = n -> n % 2 == 0;

        Predicate<Integer>result = p1.and(p2);

        System.out.println(result.test(20));




        //Combining Predicate with stream
        List<Integer> numbers = Arrays.asList(10,15,20,25,30,35);
        Predicate<Integer>isEven1 = n -> n % 2 == 0;
        numbers.stream()
                .filter(isEven1)
                .forEach(System.out::println);

        //Function — Function<T, R>
        //A Function accepts one input and transforms it into an output.
        //Function

        //apply()	Apply function to input
        //andThen()	Execute the next function after this function
        //compose()	Execute the other function before this function

        Function<Integer,Integer> square = n -> n * n;
        System.out.println(square.apply(10));

        //andThen() example
        Function<Integer, Integer> multiplyBy2 = n -> n * 2;
        Function<Integer, Integer> add10 = n -> n + 10;

        Function<Integer, Integer> result1 = multiplyBy2.andThen(add10);

        System.out.println(result1.apply(5));

        //compose() example
        Function<Integer, Integer> multiplyBy21 = n -> n * 2;
        Function<Integer, Integer> add101 = n -> n + 10;

        Function<Integer, Integer> result2 = multiplyBy2.compose(add10);

        System.out.println(result2.apply(5));

        //Consumer
        //A Consumer accepts an input but doesn't return anything. It performs an operation on the supplied value.

        Consumer<String> printName = name -> System.out.println(name);

        printName.accept("Srishti");

        //Consumer with multiple operations
        Consumer<Integer> display = n -> {
            System.out.println("Number: " + n);
            System.out.println("Square: " + n * n);
        };

        display.accept(5);

        //Consumer's andThen() method
        Consumer<String> first = s2 -> System.out.println("Hello " + s);
        Consumer<String> second = s2 -> System.out.println("Welcome to Java");

        first.andThen(second).accept("Srishti");

        //Supplier — Supplier<T>
        //A Supplier does not accept any input but returns a value.
        Supplier<String> message = () -> "Welcome to Java";

        System.out.println(message.get());

        //Generate a random number
        Supplier<Integer> randomNumber =
                () -> new Random().nextInt(100);

        System.out.println(randomNumber.get());

        //Interface  	Input	 Output	      Abstract method
        //Predicate<T>	1	     Boolean	       test()
        //Function<T,R>	1	     1 value	       apply()
        //Consumer<T>	1	     Nothing	       accept()
        //Supplier<T>	None	 1 value	        get()
    }
    @FunctionalInterface
    interface MyInterface {
        void show();
        //MyInterface has only one abstract method: show().
        //Because there is only one abstract method, it is a functional interface.
        //@FunctionalInterface is an annotation that tells the compiler to enforce this rule.
    }
//    @FunctionalInterface
//    interface MyInterface {
//        void show();
//        void display(); // Compilation error
//    } here we get the error because we are trying to declare two abstract methods

@FunctionalInterface
interface MyInterface1 {
    void show(); // Single abstract method

    default void display() {
        System.out.println("Default method");
    }

    static void info() {
        System.out.println("Static method");
    }
}
}

//A Functional Interface is an interface that contains exactly one abstract method (SAM — Single Abstract Method).
//Can a functional interface contain other methods?
//Yes! It can have:
//- One abstract method
//- Multiple default methods
//- Multiple static methods
//- Methods inherited from Object such as toString() (these don't count as additional abstract methods)

//Lambda Expression
//A lambda expression is a concise way of implementing the abstract method of a
//functional interface without creating a separate class or writing the traditional
//implementation syntax.

//lambda approach

@FunctionalInterface
interface Greeting {
    void sayHello();
}
//Instead of creating a separate implementation class, we directly provide the implementation of the abstract method.

//Lambda expression syntax
//Lambda syntax
// (parameters) →
//
//Part	Meaning
//(parameters)	Inputs to the method
//->	Lambda operator
//{ body }	Code to execute

//Types of lambda expressions
//1) Lambda with no parameters
@FunctionalInterface
interface Message {
    void display();
}

//2) Lambda with one parameter
@FunctionalInterface
interface  Square {
    int calculate(int n);
}

//3) Lambda with multiple parameters
@FunctionalInterface
interface Addition {
    int add(int a, int b);
}

//4)Lambda with an explicit return statement
@FunctionalInterface
interface Calculator {
    int calculate(int a, int b);
}

//Lambda with void return type
@FunctionalInterface
interface Printer {
    void print(String message);
}

//Lambda with multiple statements
@FunctionalInterface
interface Student {
    void showDetails();
}