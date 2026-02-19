public class Constructor {
    // Constructor(){
    //     System.out.println("Default constructor");
    // }
    // public static void main(String[] args) {
    //     Constructor c = new Constructor();
    // }

    String name;
    int age;

    Constructor(String name, int age){
        this.name = name;
        this.age = age;
    }

    public static void main(String[] args) {
        Constructor c = new Constructor("Harshita", 18);
        System.out.println("My name is "+ c.name + " And I'm " + c.age + " year old.");
    }
}
