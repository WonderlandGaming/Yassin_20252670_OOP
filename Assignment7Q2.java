package javaapplication12;

import java.util.Scanner;

class Employee {
    private String employeeName;
    private int employeeID;
    private double salary;

    public Employee() {
    }

    public Employee(String employeeName, int employeeID, double salary) {
        this.employeeName = employeeName;
        this.employeeID = employeeID;
        this.salary = salary;
    }

    public void increaseSalary(double percentage) {
        salary += salary * (percentage / 100.0);
    }

    public boolean isHighSalary() {
        return salary > 10000;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public int getEmployeeID() {
        return employeeID;
    }

    public double getSalary() {
        return salary;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        Employee[] arr = new Employee[n];
        for (int i = 0; i < n; i++) {
            sc.nextLine();
            String name = sc.nextLine();
            int id = sc.nextInt();
            double sal = sc.nextDouble();
            arr[i] = new Employee(name, id, sal);
        }
        if (n > 0) {
            double pct = sc.nextDouble();
            arr[0].increaseSalary(pct);
        }
        for (int i = 0; i < n; i++) {
            System.out.println(arr[i].getEmployeeName() + " " + arr[i].getEmployeeID() + " " + arr[i].getSalary() + " " + arr[i].isHighSalary());
        }
    }
}

public class Assignment7Q2 {
    
}
