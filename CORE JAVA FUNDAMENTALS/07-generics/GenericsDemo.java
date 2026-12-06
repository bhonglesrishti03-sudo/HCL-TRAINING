import java.util.*;

class Box<T> {
    private T value;
    void set(T value) { this.value = value; }
    T get() { return value; }
}

public class GenericsDemo {
    static <T> void printAll(List<T> values) {
        for (T value : values) System.out.println(value);
    }

    static double sumNumbers(List<? extends Number> numbers) {
        double sum = 0;
        for (Number number : numbers) sum += number.doubleValue();
        return sum;
    }

    static void addDefaults(List<? super Integer> destination) {
        destination.add(10);
        destination.add(20);
    }

    public static void main(String[] args) {
        Box<String> box = new Box<>();
        box.set("Type-safe Java");
        System.out.println(box.get());

        List<Integer> scores = new ArrayList<>(List.of(80, 90, 95));
        printAll(scores);
        System.out.println("Sum: " + sumNumbers(scores));

        List<Number> numbers = new ArrayList<>();
        addDefaults(numbers);
        System.out.println(numbers);
    }
}
