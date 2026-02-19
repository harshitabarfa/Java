public class MyThread extends Thread{
    public void run()
    {
        for(int i=1; i<=5; i++)
        {
            System.out.println("Harshita Barfa");
        }
    }
}
class Thread{
    public static void main(String[] args) {
        MyThread my = new MyThread();
        my.run();
    }
}
