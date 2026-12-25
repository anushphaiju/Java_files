
class Person {
    String name;
    int age;
    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }
}
class Employeeee extends Person {
    int employeeId;
    public Employeeee(String name, int age, int employeeId) {
        super(name, age); // Call parent constructor
        this.employeeId = employeeId;
    }
    public void displayInfo() {
        System.out.println("Employee Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Employee ID: " + employeeId);
    }
}

public class Task11 {
    public static void main(String[] args) {
        Employeeee emp = new Employeeee("Anush", 20, 1001);
        emp.displayInfo();
    }
}