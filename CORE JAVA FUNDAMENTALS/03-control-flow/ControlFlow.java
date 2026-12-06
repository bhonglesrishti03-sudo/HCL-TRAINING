public class ControlFlow {
    public static void main(String[] args) {
        int score = 78;
        if (score >= 90) {
            System.out.println("A");
        } else if (score >= 75) {
            System.out.println("B");
        } else {
            System.out.println("Keep practising");
        }

        String day = "MONDAY";
        switch (day) {
            case "MONDAY" -> System.out.println("Start of the work week");
            case "FRIDAY" -> System.out.println("Almost weekend");
            default -> System.out.println("Regular day");
        }

        for (int i = 1; i <= 5; i++) {
            if (i == 2) continue;
            if (i == 5) break;
            System.out.println(i);
        }

        int[] values = {10, 20, 30};
        for (int value : values) System.out.println(value);
    }
}
