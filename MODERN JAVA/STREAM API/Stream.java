package FUNCTIONALINTERFACE;

import java.util.Arrays;
import java.util.List;
import java.util.Random;
import java.util.stream.Stream;

public class STREAM {
    public static void main(String[] args) {
        List<Integer> marks = Arrays.asList(45, 78, 90, 32, 65, 88);
        //now we need to select marks > 60
        //in traditional approach we will use a for each loop and add all the marks > 60
        //but by using streams
        List<Integer> result = marks.stream()
                .filter(mark -> mark > 60)
                .toList();
        System.out.println(result);

        List<Integer> numbers = Arrays.asList(10,15,20,25,30);

        List<Integer> result1 = numbers.stream()
                .filter(n -> n > 15)
                .map(n -> n * 2)
                .sorted()
                .toList();

        System.out.println(result); //[40,50,60]

        //Creating Streams
        //A) From a Collection

        List<String> names = Arrays.asList("Amit", "Rahul", "Priya");

        names.stream()
                .forEach(System.out::println);

        //B) From an Array

        int[]numbers1 = {10,20,30,40};

        Arrays.stream(numbers1)
                .forEach(System.out::println);

        //C) Using Stream.of()
        //We use this when we want to create a Stream from individual elements
        Stream<String> languages = Stream.of("Java" , "Python", "C++");

        languages.forEach(System.out::println);

        //Empty Stream
        //Creates a stream containing zero elements

        Stream<String> empty = Stream.empty();
        System.out.println(empty.count());

        //Useful when a method needs to return a Stream but there is no data.

        //Stream.builder()
        //Useful when we want to add elements dynamically before creating the stream.

        Stream.Builder<String> builder = Stream.builder();
        builder.add("Java");
        builder.add("Python");
        builder.add("Spring Boot");

        Stream<String> languages1 = builder.build();
        languages1.forEach(System.out::println);


        //F) Stream.iterate()
        //Generates values based on a previous value.

        Stream.iterate(2, n -> n+2)
                .limit(5)
                .forEach(System.out::println); // 2,4,6,8,10
//The two-argument version can generate an infinite Stream, so use limit() or another appropriate short-circuiting operation.


        //G) Stream.generate()
        //Generates values using a supplier

        Stream.generate(() -> new Random().nextInt(100))
        .limit(5)
                .forEach(System.out::println);

        //H) Parallel Stream
        List<Integer> numbers2 = Arrays.asList(1, 2, 3, 4);

        numbers2.parallelStream()
                .forEach(System.out::println);

        //TASK1
        //Create a Stream from a List.
        List<Integer> task = Arrays.asList(10,20,30,40,50);
        task.stream()
                .forEach(System.out::println);

        //Create a Stream from an array.
        Integer[]numbers3 = {10,20,30,40,50};
        Arrays.stream(numbers3)
                .forEach(System.out::println);

        //Create a Stream using Stream.of().
        Stream<String> words = Stream.of("I" , "Love" , "Java");
                words.forEach(System.out::println);

        //Generate the first 10 even numbers using iterate().
        Stream.iterate(0, n -> n + 2)
                .limit(10)
                .forEach(System.out::println);
        //Generate five random numbers using generate().
        Random random = new Random();
        Stream.generate(() -> random.nextInt(100))
                .limit(5)
                .forEach(System.out::println);


        
    }
}