package sheet.pkg9;

class Employee {
    protected String Name;
    protected double Salary;
    public Employee(String Name, double Salary){
        this.Name = Name;
        this.Salary = Salary;
    }
        protected void displayInfo(){
            System.out.print("Name: " + ", Salary: " + Salary);
        }
    }
}

class Manager extends Employee {
    private String department;
        public Manager(String Name, double Salary, String department){
            super(Name, Salary);
            this.department = department;
        }
        
        @Override
        public void displayInfo(){
            System.out.print("Name: " + ", Salary: " + Salary + ", Department: " + department);
        }
        public String getDepartment() {
        return department;
        }
}


public class Sheet9 {

    
    public static void main(String[] args) {
        Employee emp = new Manager("Ali", 15000.0, "IT");

        
        emp.displayInfo();

        
        if (emp instanceof Manager) {
            Manager mgr = (Manager) emp;

            
            System.out.println("Department: " + mgr.getDepartment());
        }
    }
    
}
