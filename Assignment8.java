package assignment8;


class Employee {
    private int employeeId;
    private String name;
    private double basicSalary;

    public Employee(int employeeId, String name, double basicSalary) {
        this.employeeId = employeeId;
        this.name = name;
        this.basicSalary = basicSalary;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getBasicSalary() {
        return basicSalary;
    }

    public void setBasicSalary(double basicSalary) {
        this.basicSalary = basicSalary;
    }

    public double calculateSalary() {
        return basicSalary;
    }

    public double calculateSalary(double bonus) {
        return calculateSalary() + bonus;
    }

    public void displayInfo() {
        System.out.println(toString());
    }

    @Override
    public String toString() {
        return "Employee ID: " + employeeId + ", Name: " + name + ", Basic Salary: " + basicSalary + " EGP";
    }
}

class Lecturer extends Employee {
    private String specialization;
    private int numberOfCourses;

    public Lecturer(int employeeId, String name, double basicSalary, String specialization, int numberOfCourses) {
        super(employeeId, name, basicSalary);
        this.specialization = specialization;
        this.numberOfCourses = numberOfCourses;
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    public int getNumberOfCourses() {
        return numberOfCourses;
    }

    public void setNumberOfCourses(int numberOfCourses) {
        this.numberOfCourses = numberOfCourses;
    }

    @Override
    public double calculateSalary() {
        return super.calculateSalary() + (numberOfCourses * 1000.0);
    }

    @Override
    public void displayInfo() {
        System.out.println(toString());
    }

    @Override
    public String toString() {
        return super.toString() + ", Specialization: " + specialization + ", Courses: " + numberOfCourses;
    }
}

class AdministrativeEmployee extends Employee {
    private String department;
    private int workingHours;

    public AdministrativeEmployee(int employeeId, String name, double basicSalary, String department, int workingHours) {
        super(employeeId, name, basicSalary);
        this.department = department;
        this.workingHours = workingHours;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public int getWorkingHours() {
        return workingHours;
    }

    public void setWorkingHours(int workingHours) {
        this.workingHours = workingHours;
    }

    @Override
    public double calculateSalary() {
        return super.calculateSalary() + (workingHours * 50.0);
    }

    @Override
    public void displayInfo() {
        System.out.println(toString());
    }

    @Override
    public String toString() {
        return super.toString() + ", Department: " + department + ", Working Hours: " + workingHours;
    }
}


public class Assignment8 {

    
    
    public static void main(String[] args) {
        
        Lecturer lecturer = new Lecturer(101, "Dr. Ahmed Hassan", 15000.0, "Computer Science", 3);
        AdministrativeEmployee admin = new AdministrativeEmployee(201, "Sara Ali", 8000.0, "Student Affairs", 40);

        lecturer.displayInfo();
        admin.displayInfo();

        System.out.println("Lecturer Salary: " + lecturer.calculateSalary() + " EGP");
        System.out.println("Administrative Employee Salary: " + admin.calculateSalary() + " EGP");

        System.out.println("Lecturer Salary with Bonus: " + lecturer.calculateSalary(2000.0) + " EGP");
        System.out.println("Administrative Employee Salary with Bonus: " + admin.calculateSalary(1000.0) + " EGP");

        System.out.println(lecturer);
        System.out.println(admin);

        Employee empRef = lecturer;
        System.out.println("Salary via Employee reference (Lecturer): " + empRef.calculateSalary() + " EGP");
        
    }
    
}