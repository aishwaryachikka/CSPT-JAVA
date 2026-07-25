import java.util.Scanner;
 class person {
    String name;
    int age;
    public void acceptPerson() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Name: ");
        name = sc.nextLine();
        System.out.print("Enter Age: ");
        age = sc.nextInt();
    }
    public void persondetails() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
}
}
 class Employee extends person {
    String empId;
    String salary;
    public void acceptEmployee() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Employee ID: ");
        empId = sc.nextLine();
        System.out.print("Enter Salary: ");
        salary = sc.nextLine();
    }
    public void employeedetails() {
        System.out.println("Employee ID: " + empId);
        System.out.println("Salary: " + salary);
    }
}
class Manager extends Employee{
    String department;
    double bonus;
    public void acceptManager() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Department: ");
        department = sc.nextLine();
        System.out.print("Enter Bonus: ");
        bonus = sc.nextDouble();
    }
    public void managerdetails() {
        System.out.println("Department: " + department);
    }
}
public class SalaryCalculator {
    public static void main(String[] args) {
        Manager m1 = new Manager();
        m1.acceptPerson();
        m1.acceptEmployee();
        m1.acceptManager();
        System.out.println("\nManager Details:");
        m1.persondetails();
        m1.employeedetails();
        m1.managerdetails();
        double totalSalary = Double.parseDouble(m1.salary) + m1.bonus;
        System.out.println("Total Salary: " + totalSalary);
    }
}
    

