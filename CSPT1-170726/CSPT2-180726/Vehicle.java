 class Vehicle {
    public void drive(){
    
    }
}
class Car extends Vehicle{
    public void drive(){
        System.out.println("Repairing a car");
    }
    void main(){
        this.drive();
        super.drive();
    }
}
