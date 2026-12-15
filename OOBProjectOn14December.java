package oob.project.on.pkg14.december;

import java.util.Scanner;

class Student {
    int id;
    String name;
    double[] grades;

    Student(int id, String name, int numSubjects) {
        this.id = id;
        this.name = name;
        grades = new double[numSubjects];
    }

    double calculateAverage() {
        double sum = 0;
        for (int i = 0; i < grades.length; i++) {
            sum = sum + grades[i];
        }
        return sum / grades.length;
    }

    char getLetterGrade() {
        double avg = calculateAverage();
        if (avg >= 90) {
            return 'A';
        } else if (avg >= 80) {
            return 'B';
        } else if (avg >= 70) {
            return 'C';
        } else if (avg >= 60) {
            return 'D';
        } else {
            return 'F';
        }
    }

    void setGrades(double[] newGrades) {
        grades = newGrades;
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.printf("Average: %.2f%n", calculateAverage());
        System.out.println("Letter Grade: " + getLetterGrade());
        System.out.println("-------------------------");
    }
}

class StudentManager {
    Student[] students = new Student[100];
    int count = 0;

    void addStudent(int id, String name, int numSubjects) {
        if (count >= 100) {
            System.out.println("Cabinet is full!");
            return;
        }
        students[count] = new Student(id, name, numSubjects);
        count++;
        System.out.println("Student added successfully!");
    }

    Student findById(int id) {
        for (int i = 0; i < count; i++) {
            if (students[i].id == id) {
                return students[i];
            }
        }
        return null;
    }

    void enterGrades(int id, Scanner input) {
        Student s = findById(id);
        if (s == null) {
            System.out.println("Student not found!");
            return;
        }
        for (int i = 0; i < s.grades.length; i++) {
            System.out.print("Enter grade for subject " + (i + 1) + ": ");
            s.grades[i] = input.nextDouble();
        }
        System.out.println("Grades saved successfully!");
    }

    void searchStudent(int id) {
        Student s = findById(id);
        if (s == null) {
            System.out.println("Student not found!");
        } else {
            System.out.println("Student Found:");
            s.display();
        }
    }
    
    void calculateAllAverages() {
    for (int i = 0; i < count; i++) {
        students[i].calculateAverage();
    }
    System.out.println("Averages calculated for all students!");
    }

    void displayAll() {
    System.out.println("--- All Students ---");
    for (int i = 0; i < count; i++) {
        students[i].display();
    }
    }
    
}


public class OOBProjectOn14December {

    
    
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
    StudentManager manager = new StudentManager();
    int choice;

    do {
    System.out.println("========== Student Grade Management ==========");
    System.out.println("1. Add new student");
    System.out.println("2. Enter grades for a student");
    System.out.println("3. Calculate averages for all students");
    System.out.println("4. Display all students");
    System.out.println("5. Search for a student by ID");
    System.out.println("0. Exit");
    System.out.print("Choose an option: ");
    choice = input.nextInt();

    if (choice == 1) {
        System.out.print("Enter Student ID: ");
        int id = input.nextInt();
        input.nextLine();
        System.out.print("Enter Student Name: ");
        String name = input.nextLine();
        System.out.print("Enter number of subjects: ");
        int n = input.nextInt();
        manager.addStudent(id, name, n);
    } else if (choice == 2) {
        System.out.print("Enter Student ID to add grades: ");
        manager.enterGrades(input.nextInt(), input);
    } else if (choice == 3) {
        manager.calculateAllAverages();
    } else if (choice == 4) {
        manager.displayAll();
    } else if (choice == 5) {
        System.out.print("Enter Student ID to search: ");
        manager.searchStudent(input.nextInt());
    } else if (choice == 0) {
        System.out.println("Exiting program... Goodbye!");
    } else {
        System.out.println("Invalid option!");
    }
    System.out.println("------------------------------------------------");
    } while (choice != 0);

        
    }
    
}