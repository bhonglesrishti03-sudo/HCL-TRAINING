package FUNCTIONALINTERFACE;
import java.util.*;
public class TerminalOperations {
    public static void main(String[] args) {

        //Terminal operations trigger the execution of the stream pipeline and produce a result or side effect
        //After a terminal operation, the stream cannot be reused.
        //forEach()	           Process each element	                            void
        //count()	           Count elements	                                long
        //collect()      	   Gather elements into a collection/result	Depends on collector
        //toArray()	           Convert into array	                    Object[] or typed array
        //reduce()	           Combine elements into one result	        Optional or supplied result type
        //min() / max()	       Find smallest/largest	                Optional
        //findFirst()	       Find first element	                    Optional
        //findAny()	           Find any element	                        Optional
        //anyMatch()	       At least one matches	                    boolean
        //allMatch()	       Every element matches	                boolean
        //noneMatch()	       No elements match	                    boolean

        List<Integer>nums = Arrays.asList(10,20,30,40,50);
        long count = nums.stream().count();
        int min = nums.stream()
                .min(Integer::compareTo)
                .orElse(0);

        int max = nums.stream()
                .max(Integer::compareTo)
                .orElse(0);

        int first = nums.stream()
                .findFirst()
                .orElse(-1);

        System.out.println(count);
        System.out.println(min);
        System.out.println(max);
        System.out.println(first);

        //orElse(): these methods return an Optional, because the stream might be empty.

        //reduce() - used to combine stream elements into a single result
        List<Integer> nums1 = Arrays.asList(10,20,30,40);
        int sum = nums1.stream()
                .reduce(0,(a,b) -> a+b);
        System.out.println(sum);

        //Matching operations
        List<Integer> nums2 = List.of(10,20,30);

        boolean a = nums2.stream().anyMatch(n -> n > 25);
        boolean b = nums2.stream().allMatch(n -> n > 5);
        boolean c = nums2.stream().noneMatch(n -> n < 0);

        // All will return true
    }
}