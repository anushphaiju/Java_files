abstract class Employee{
    String name;
    int id;
    Employee(String name, int id) {
        this.name = name;
        this.id = id;
    }
    abstract double calculateSalary();
    void getDetails() {
        System.out.println("ID: " + id + ", Name: " + name);
    }
}
class FullTimeEmployee extends Employee {
    double monthlySalary;
    FullTimeEmployee(String name, int id, double monthlySalary) {
        super(name, id);
        this.monthlySalary = monthlySalary;
    }

    double calculateSalary() {
        return monthlySalary;
    }
}
class PartTimeEmployee extends Employee {
    double hourlyRate;
    int hoursWorked;

    PartTimeEmployee(String name, int id, double hourlyRate, int hoursWorked) {
        super(name, id);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }
    double calculateSalary() {
        return hourlyRate * hoursWorked;
    }
}
public class Task9 {
    public static void main(String[] args) {
        FullTimeEmployee ftEmp = new FullTimeEmployee("Anush", 101, 45000.0);
        PartTimeEmployee ptEmp = new PartTimeEmployee("Phaiju", 102, 250.0, 60);

        ftEmp.getDetails();
        System.out.println("Monthly Salary: " + ftEmp.calculateSalary() + "\n");

        ptEmp.getDetails();
        System.out.println("Monthly Salary: " + ptEmp.calculateSalary());
    }
}