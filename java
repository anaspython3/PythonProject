//https://www.cypress.io/app#browser_testing
//https://docs.pytest.org/en/stable/how-to/usage.html

package javaapplication1;

public class Employee {
    private String name;
    private double basicSalary;
    private String job;
    private char gender;

    // 1. Default Constructor
    public Employee() {
        this.name = "Unknown";
        this.basicSalary = 0.0;
        this.job = "N/A";
        this.gender = 'U';
    }

    // 2. Parameterized Constructor (All fields)
    public Employee(String name, double basicSalary, String job, char gender) {
        this.name = name;
        this.basicSalary = basicSalary;
        this.job = job;
        this.gender = gender;
    }

    // 3. Partial Constructor (using this() reference)
    public Employee(String name, String job) {
        this(name, 0.0, job, 'U'); // Calls constructor #2
    }

    // 4. Copy Constructor
    public Employee(Employee other) {
        this.name = other.name;
        this.basicSalary = other.basicSalary;
        this.job = other.job;
        this.gender = other.gender;
    }

    // toString() method
    @Override
    public String toString() {
        return "Employee[Name=" + name + ", BasicSalary=" + basicSalary +
               ", Job=" + job + ", Gender=" + gender + "]";
    }

    // netSalary() method
    public double netSalary(double allowances, double discounts) {
        return this.basicSalary + allowances - discounts;
    }

    // Main method
    public static void main(String[] args) {
        // Creating 4 objects using different constructors
        Employee e1 = new Employee("Alice", 5000, "Manager", 'F');
        Employee e2 = new Employee("Bob", 3000, "Developer", 'M');
        Employee e3 = new Employee("Charlie", "Designer"); // Uses #3
        Employee e4 = new Employee(e1); // Copy constructor #4

        Employee[] employees = {e1, e2, e3, e4};

        // Displaying info and calculating net salary
        for (int i = 0; i < employees.length; i++) {
            System.out.println("--- Employee " + (i + 1) + " ---");
            System.out.println(employees[i].toString());
            // Sample allowance 500, discount 100
            System.out.println("Net Salary: $" + employees[i].netSalary(500, 100));
        }
    }
}
