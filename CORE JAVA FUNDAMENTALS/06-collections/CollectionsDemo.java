import java.util.*;

class Student {
    final String name;
    final int marks;

    Student(String name, int marks) {
        this.name = name;
        this.marks = marks;
    }

    @Override
    public String toString() {
        return name + " (" + marks + ")";
    }
}

public class CollectionsDemo {
    public static void main(String[] args) {
        List<String> names = new ArrayList<>(List.of("Mira", "Aman", "Mira"));
        Set<String> uniqueNames = new LinkedHashSet<>(names);
        Map<Integer, String> students = new HashMap<>();
        students.put(101, "Mira");
        students.put(102, "Aman");

        Queue<String> tasks = new ArrayDeque<>();
        tasks.offer("Compile");
        tasks.offer("Test");

        List<Student> classList = new ArrayList<>(List.of(
            new Student("Mira", 91), new Student("Aman", 84)
        ));
        classList.sort(Comparator.comparingInt((Student s) -> s.marks).reversed());

        System.out.println("List: " + names);
        System.out.println("Set: " + uniqueNames);
        System.out.println("Map lookup: " + students.get(101));
        System.out.println("Queue poll: " + tasks.poll());
        System.out.println("Sorted: " + classList);
    }
}
