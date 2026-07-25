abstract class Employee {
    abstract  public double salary(double x);
    abstract public String info(String s);
 
}
 class Manager extends Employee{
    public double salary(double a){
        return a;
    }
    public String info(String t){
        return t;
    }
}
class Programmer extends Employee {
    public double salary(double a) {
        return a;
    }

    public String info(String t) {
        return t;
    }
}

class MainEmp{
    void main(){
        Manager m = new Manager();
        Programmer p = new Programmer();
        System.out.println("Manager Salary: " + m.salary(50000));
        System.out.println("Manager Info: " + m.info("Manager"));

        System.out.println("Programmer Salary: " + p.salary(40000));
        System.out.println("Programmer Info: " + p.info("Programmer"));
    
    }
}