class Sup {
    void SuperClass(){
        System.out.println("It is a SuperClass");
    }
}
class sub extends Sup {
    void SubClass(){
        System.out.println("It is a SubClass");
    }
}
class Single {
    public static void main(String[] args) {
        sub s1 = new sub();
        s1.SuperClass();
        s1.SubClass();
    }
}