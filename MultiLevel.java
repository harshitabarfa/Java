class Grandparent{
    void show(){
        System.out.println("Hello Grandparent");
    }
}
class Parent extends Grandparent{
    void display(){
        System.out.println("Hello parent");
    }
}
class Child extends Parent{
    void print(){
        System.out.println("Hello child");
    }
}
public class MultiLevel {
    public static void main(String[] args) {
        Child c1 = new Child();
        c1.show();
        c1.display();
        c1.print();
    }
}
