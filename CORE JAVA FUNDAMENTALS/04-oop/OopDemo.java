interface Payable {
    double calculatePay();
}

abstract class Employee implements Payable {
    private final String name;

    protected Employee(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public abstract String role();

    public void introduce() {
        System.out.println(name + " works as " + role());
    }
}

class Developer extends Employee {
    private final double monthlySalary;

    Developer(String name, double monthlySalary) {
        super(name);
        this.monthlySalary = monthlySalary;
    }

    @Override
    public String role() {
        return "Developer";
    }

    @Override
    public double calculatePay() {
        return monthlySalary;
    }

    // Overloading: same name, different parameter list
    public void code(String language) {
        System.out.println("Coding in " + language);
    }

    public void code(String language, int hours) {
        System.out.println("Coding in " + language + " for " + hours + " hours");
    }
}

public class OopDemo {
    public static void main(String[] args) {
        Employee employee = new Developer("Aarav", 55000);
        employee.introduce(); // runtime overriding
        System.out.println("Pay: " + employee.calculatePay());
        Developer developer = (Developer) employee;
        developer.code("Java");
        developer.code("Java", 3);
    }
}
