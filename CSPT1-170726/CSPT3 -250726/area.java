class Shape{
    void calculateArea(){
        System.out.println("Area of shape");
    }
}
class Circle extends Shape{
    double radius;
    Circle(double radius){
        this.radius = radius;
    }
    @Override
    void calculateArea(){
        System.out.println("Area of circle"+(Math.PI*radius*radius));

    }
}
class Rectangle extends Shape{
    double length;
    double breadth;
    Rectangle(double length,double breadth){
        this.length = length;
        this.breadth = breadth;
    }
    @Override
    void calculateArea(){
        System.out.println("Area of rectangle"+(length*breadth));
    }
}
class Triangle extends Shape{
    double base;
    double height;
    Triangle(double base,double height){
        this.base = base;
        this.height = height;
    }
    @Override
    void calculateArea(){
        System.out.println("Area of triangle"+(0.5*base*height));
    }
}
public class area {
    public static void main(String[] args) {
        Shape s1 = new Circle(5);
        s1.calculateArea();
        Shape s2 = new Rectangle(4,5);
        s2.calculateArea();
        Shape s3 = new Triangle(3,4);
        s3.calculateArea();
    }
}