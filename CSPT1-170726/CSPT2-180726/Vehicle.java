 class vehicle {
    public void drive(){
        System.out.println("Driving a vehicle");
    
    }
}
class Car extends vehicle{
    @Override
    public void drive(){
        System.out.println("Repairing a car");
    }

    void show(){
        this.drive();
        super.drive();
    }
}
public class Vehicle {
    public static void main(String[] args) {
        Car c = new Car();
        c.show();
    }
}
