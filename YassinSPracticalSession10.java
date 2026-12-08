package yassin.s.practical.session.pkg10;

class Student {
    private int studentId;
    private String studentName;
    private static int studentCount = 0;

    public Student(int studentId, String studentName) {
        this.studentId = studentId;
        this.studentName = studentName;
        studentCount++;
    }

    public int getStudentId() {
        return studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public static int getStudentCount() {
        return studentCount;
    }

    public void displayInfo() {
        System.out.println("Student ID: " + studentId + ", Name: " + studentName);
    }
}


public class YassinSPracticalSession10 {

    

    public static void main(String[] args) {
        
        Student s1 = new Student(101, "Alice");
        Student s2 = new Student(102, "Bob");
        Student s3 = new Student(103, "Charlie");
        Student s4 = new Student(104, "Diana");

        s1.displayInfo();
        s2.displayInfo();
        s3.displayInfo();
        s4.displayInfo();

        System.out.println("Total Students: " + Student.getStudentCount());

        System.out.println(
            "Explanation: getStudentCount() is declared with the 'static' keyword, which means it belongs " +
            "to the Student class itself rather than to any individual instance. Because it doesn't depend on " +
            "instance variables (which require an object), you can call it directly using the class name " +
            "(Student.getStudentCount()) without instantiating another Student object."
        );
        
    }
    
}
