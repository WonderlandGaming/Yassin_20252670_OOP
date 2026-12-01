import java.util.Objects;

class Employee {
    protected String name;
    protected double baseSalary;

    public Employee(String name, double baseSalary) {
        this.name = name;
        this.baseSalary = baseSalary;
    }

    public double calculatePay() {
        return baseSalary;
    }

    public double calculatePay(double bonus) {
        return baseSalary + bonus;
    }

    public String getDetails() {
        return "Employee: " + name + " | Base Pay: $" + baseSalary;
    }
}

class Manager extends Employee {
    private String department;
    private double bonus;

    public Manager(String name, double baseSalary, String dept, double bonus) {
        super(name, baseSalary);
        this.department = dept;
        this.bonus = bonus;
    }

    public String getDepartment() {
        return department;
    }

    @Override
    public double calculatePay() {
        return baseSalary + bonus;
    }

    @Override
    public String getDetails() {
        return "Manager: " + name + " | Dept: " + department + " | Total Pay: $" + calculatePay();
    }
}

class Developer extends Employee {
    private String programmingLanguage;

    public Developer(String name, double baseSalary, String lang) {
        super(name, baseSalary);
        this.programmingLanguage = lang;
    }

    public String getProgrammingLanguage() {
        return programmingLanguage;
    }

    @Override
    public double calculatePay() {
        return baseSalary * 1.10;
    }

    @Override
    public String getDetails() {
        return "Developer: " + name + " | Language: " + programmingLanguage + " | Total Pay: $" + calculatePay();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Developer)) return false;
        Developer dev = (Developer) o;
        return Double.compare(dev.baseSalary, baseSalary) == 0 &&
               Objects.equals(programmingLanguage, dev.programmingLanguage);
    }
}

public class Sheet9Q2 {
    public static void processEmployee(Employee emp) {
        System.out.println(emp.getDetails());
        System.out.println("  -> Pay with standard $500 corporate bonus: $" + emp.calculatePay(500));
        if (emp instanceof Manager) {
            Manager m = (Manager) emp;
            System.out.println("  -> [Manager Specific Call] Department: " + m.getDepartment());
        } else if (emp instanceof Developer) {
            Developer d = (Developer) emp;
            System.out.println("  -> [Developer Specific Call] Language: " + d.getProgrammingLanguage());
        }
        System.out.println();
    }

    public static void main(String[] args) {
        System.out.println("==========================================");
        System.out.println("  1. POLYMORPHIC METHOD PROCESSING & DOWNCASTING");
        System.out.println("==========================================");

        Manager emp1 = new Manager("Mohammed", 85000.0, "IT Operations", 12000.0);
        Developer emp2 = new Developer("Salma", 75000.0, "Java");
        Developer emp3 = new Developer("Salma", 75000.0, "Java");

        processEmployee(emp1);
        processEmployee(emp2);

        System.out.println("==========================================");
        System.out.println("  2. EQUALITY COMPARISON (== vs .equals())");
        System.out.println("==========================================");
        System.out.println("Comparing emp2 (Developer) and emp3 (Developer):");
        System.out.println("emp2 == emp3     : " + (emp2 == emp3) + " (Reference Comparison)");
        System.out.println("emp2.equals(emp3) : " + emp2.equals(emp3) + " (Content Comparison)");
    }
}