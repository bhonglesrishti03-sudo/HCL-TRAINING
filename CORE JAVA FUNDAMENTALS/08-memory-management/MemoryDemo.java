import java.util.ArrayList;
import java.util.List;

public class MemoryDemo {
    private static void createLocalObjects() {
        List<String> values = new ArrayList<>();
        values.add("Object stored on the heap");
        System.out.println(values.get(0));
        // Once no reachable reference remains, the object may become eligible for GC.
    }

    public static void main(String[] args) {
        createLocalObjects();
        System.out.println("GC timing is managed by the JVM; it is not deterministic.");
    }
}
