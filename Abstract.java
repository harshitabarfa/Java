abstract class Animal{
    abstract void sound();
    void sleep(){
        System.out.println("Animal Sleeps");
    }
}
class Dog extends Animal{
    void sound(){
        System.out.println("Dog Barks");
    }
}
class Abstract{
    public static void main(String[] args) {
        Animal dog = new Dog();
        dog.sleep();
        dog.sound();
    }
}