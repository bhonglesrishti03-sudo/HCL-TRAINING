package FUNCTIONALINTERFACE;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
public class CollectorsAPI {
    public static void main(String[] args) {
        //Collectors are used to accumulate Stream elements into collections or aggregated results.
        //Collector	                           Purpose
        //Collectors.toList()	               Convert to List
        //Collectors.toSet()	               Convert to Set
        //Collectors.toMap()	               Convert to Map
        //Collectors.groupingBy()	           Group elements
        //Collectors.partitioningBy()	       Divide into true/false groups
        //Collectors.joining()	               Combine Strings
        //Collectors.counting()	               Count elements
        //Collectors.summingInt()	           Calculate sum
        //Collectors.averagingInt()	           Calculate average

        //groupingBy()

        List<String> names = List.of("Amit" , "Anu" , "Rahul" , "Riya");

        Map<Character , List<String>> result = names.stream()
                .collect(Collectors.groupingBy(name -> name.charAt(0)));
        System.out.println(result);

        //partitioningBy()

        List<Integer> nums = List.of(1,2,3,4,5,6);
        Map<Boolean , List<Integer>> result1 = nums.stream()
                .collect(Collectors.partitioningBy(n -> n % 2 == 0));

        //joining()
        List<String> names1 = List.of("Amit", "Rahul", "Riya");

        String result2 = names.stream()
                .collect(Collectors.joining(", "));


        //Output: Amit, Rahul, Riya

        //PARALLEL STREAMS
        // allow multiple elements to be processed concurrently using multiple threads.

        //Sequential Stream	                        Parallel Stream
        //Sequential processing	                    Concurrent processing
        //stream()	                                parallelStream()
        //Lower coordination overhead	            Higher coordination overhead
        //Suitable for small datasets	            Can benefit large, CPU-intensive workloads

    }
}
