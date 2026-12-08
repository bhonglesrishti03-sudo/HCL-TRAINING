package FUNCTIONALINTERFACE;
import java.util.*;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class ItermediateOperations {
    public static void main(String[] args) {
        // filter() - It selects elements based on a condition


        List<Integer> numbers = Arrays.asList(10, 15, 20, 25, 30);

        numbers.stream()
                .filter(n -> n % 2 == 0)
                .forEach(System.out::println);

        //map() - transform each element
        List<String> names = Arrays.asList("Srishti" , "Rahul" , "Aman");
        names.stream()
                .map(name -> name.toUpperCase())
                .forEach(System.out::println);

        //we can also write .map(String::toUpperCase)
        //map() takes a Function<T,R> and transforms each element into another value

        //flatMap() - flatten nested data

        List<List<Integer>> numbers1 = Arrays.asList(
                Arrays.asList(1, 2),
                Arrays.asList(3, 4),
                Arrays.asList(5, 6)
        );

        numbers1.stream()
                .flatMap(list -> list.stream())
                .forEach(System.out::println); // 1 2 3 4 5 6
        //map() - it transforms each list into a stream ,  but keeps the nested structure
        //[[1, 2], [3, 4], [5, 6]]
        //
        //[[1, 2], [3, 4], [5, 6]]

        //using flatMap()
        //Flattens the nested streams into one stream
        //[[1, 2], [3, 4], [5, 6]] -----> [1,2,3,4,5,6]


        //sorted() - Sort elements
        //By default numbers are sorted in ascending order and strings alphabetically

        List<Integer> numbers2 = Arrays.asList(50,10,40,20,30);
        numbers2.stream()
                .sorted()
                .forEach(System.out::println);

        //for descending order
        numbers2.stream()
                .sorted(Comparator.reverseOrder())
                .forEach(System.out::println);

        //for custom objects
        //employees.stream()
        //         .sorted(Comparator.comparing(Employee::getSalary))
        //         .forEach(System.out::println);

        //descending salary
        //.sorted(Comparator.comparing(Employee::getSalary).reversed())

        //distinct() - remove duplicates
        List<Integer> numbers3 = Arrays.asList(10,20,30,20,40);
        numbers3.stream()
                .distinct()
                .forEach(System.out::println);

        //It uses equals() to identify duplicates. For custom objects, implement equals() and hashCode() appropriately if you want logical duplicates removed.

        //limit() and skip()
        //limit(n) - keeps only the first n elements
        //skip(n) - skips the first n elements

        List<Integer> numbers4 = Arrays.asList(10, 20, 30, 40, 50, 60);
        numbers4.stream()
                .limit(3)
                .forEach(System.out::println);

        numbers4.stream()
                .skip(3)
                .forEach(System.out::println);


        //peek() - Inspect elements during processing
        //peek() lets you observe elements as they pass through a pipeline. It is primarily useful for debugging

        List<Integer> numbers5 = Arrays.asList(10,20,30);

        numbers5.stream()
                .peek(n -> System.out.println("Original:" + n))
                .map(n -> n * 2)
                .peek(n-> System.out.println("After map : " + n))
                .collect(Collectors.toList());

        //takeWith() and dropWhile()
        //takeWhile() takes the elements while the condition remains true.It stops at the first failure.
        List<Integer> numbers6 = Arrays.asList(2, 4, 6, 7, 8, 10);

        numbers6.stream()
                .takeWhile(n -> n % 2 == 0)
                .forEach(System.out::println); // 2 4 6

        //dropWhile() skips elements while the condition remains true, then returns the remaining elements
        numbers6.stream()
                .dropWhile(n-> n % 2 == 0)
                .forEach(System.out::println); // 7 8 10


    }
}