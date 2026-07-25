class Animal{
    public void makeSound(){
        System.out.println("Bark");
    }
}
class Cat extends Animal{
    public void makeSound(){
        System.out.println("The cat meows");
    }
    void main(){
        this.makeSound();
        super.makeSound();
    }
    public static void main(String[] args) {
        Cat c = new Cat();
        c.main();
    }
}
