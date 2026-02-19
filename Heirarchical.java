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
class Child extends Grandparent{
    void print(){
        System.out.println("Hello child");
    }
}
public class Heirarchical {
    public static void main(String[] args) {
        Parent p1 = new Parent();
        Child c1 = new Child();
    
        p1.show();
        p1.display(); 

        c1.show();
        c1.print();
    }
}
