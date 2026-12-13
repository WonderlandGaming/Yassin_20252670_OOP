package sheet.pkg11.tutorial;

import java.util.Arrays;

interface Printable {
    void display();
}

class Employee implements Printable, Comparable<Employee> {
    private String name;
    private int id;
    private double salary;

    public Employee(String name, int id, double salary) {
        this.name = name;
        this.id = id;
        this.salary = salary;
    }

    @Override
    public void display() {
        System.out.println("ID: " + id + ", Name: " + name + ", Salary: " + salary);
    }

    @Override
    public int compareTo(Employee o) {
        return Double.compare(this.salary, o.salary);
    }
}

public class Sheet11Tutorial {
    public static void main(String[] args) {
        Employee[] employees = {
            new Employee("Alice", 101, 55000.0),
            new Employee("Bob", 102, 42000.0),
            new Employee("Charlie", 103, 68000.0)
        };

        System.out.println("Before sorting:");
        for (Employee emp : employees) {
            emp.display();
        }

        Arrays.sort(employees);

        System.out.println("After sorting:");
        for (Employee emp : employees) {
            emp.display();
        }
    }
}