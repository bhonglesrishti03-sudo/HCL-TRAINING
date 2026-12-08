What is Stream ?
Stream as way to process sequences of data using a declarative and functional
programming approach.

Stream pipeline
A stream pipeline consist of three parts:-

1) Source
List<Integer> numbers
Provides the input data.

2)Intermediate operations
.filter() → .map() → .sorted()
Process and transform the elements.

3)Terminal operation
.toList()
Triggers execution and produces the result.

Creating Streams
A) From a Collection
List<String> names = Arrays.asList("Amit", "Rahul", "Priya");

        names.stream()
                .forEach(System.out::println);
stream() creates a sequential Stream from a Collection.

B)From an Array

We use Arrays.stream().
int[] numbers = {10, 20, 30, 40};

Arrays.stream(numbers)
      .forEach(System.out::println);

For an int[], this returns an IntStream, not Stream<Integer>.

//C) Using Stream.of()
        //We use this when we want to create a Stream from individual elements
        Stream<String> languages = Stream.of("Java" , "Python", "C++");

        languages.forEach(System.out::println);

D) Empty Stream
        //Creates a stream containing zero elements

        Stream<String> empty = Stream.empty();
        System.out.println(empty.count());

        //Useful when a method needs to return a Stream but there is no data.

 //E) Stream.builder()
        //Useful when we want to add elements dynamically before creating the stream.

        Stream.Builder<String> builder = Stream.builder();
        builder.add("Java");
        builder.add("Python");
        builder.add("Spring Boot");

        Stream<String> languages1 = builder.build();
        languages1.forEach(System.out::println);

Once build() is called, the builder is closed to further additions.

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

This generates five random numbers between 0 and 99.

Remember the difference:
iterate()	                                            generate()
Uses a seed value	                                  Uses a Supplier
Next value depends on previous value	              Each value comes from the Supplier
Example: 2, 4, 6, 8	                                  Example: random numbers

 //H) Parallel Stream
        List<Integer> numbers2 = Arrays.asList(1, 2, 3, 4);

        numbers2.parallelStream()
                .forEach(System.out::println);

A parallel Stream processes elements using multiple threads.

The output order is not guaranteed with forEach().