import java.util.Scanner;

class Person {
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
        System.out.println("Age " + age);
    }
}

class Student extends Person {
    String rollNo;
    String course;

    public void acceptStudent() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Roll No: ");
        rollNo = sc.nextLine();
        System.out.print("Enter Course: ");
        course = sc.nextLine();
    }

    public void studentdetails() {
        System.out.println("Roll No: " + rollNo);
        System.out.println("Course: " + course);
    }
}

public class Main {
    public static void main(String[] args) {
        Student s1 = new Student();

        s1.acceptPerson();
        s1.acceptStudent();

        System.out.println("\nStudent Details:");
        s1.persondetails();
        s1.studentdetails();
    }
}
