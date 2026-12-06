import java.util.Arrays;

public class LanguageBasics {
    public static void main(String[] args) {
        int age = 21;
        final double PI = 3.14159;
        long widened = age;             // widening: int -> long
        int narrowed = (int) 9.8;       // narrowing: fractional part is lost

        int[] marks = {82, 91, 76};
        System.out.println("Age: " + age + ", PI: " + PI);
        System.out.println("Widened: " + widened + ", narrowed: " + narrowed);
        System.out.println("Array length: " + marks.length);
        System.out.println(Arrays.toString(marks));

        String first = new String("Java");
        String second = new String("Java");
        System.out.println(first == second);       // false: different objects
        System.out.println(first.equals(second));  // true: same text
    }
}
