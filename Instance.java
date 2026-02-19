public class Instance {
    String name;
    int age = 19;
    
    public Instance()
    {
        this.name = "Harshita Barfa";
    }

    public static void main(String[] args) {
        Instance name = new Instance();
        System.out.println(name.name);
        System.out.println(name.age);
    }
}
