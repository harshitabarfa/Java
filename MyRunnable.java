class TableOfFive implements Runnable{
    public void run(){
        for(int i=1; i<=10; i++){
            System.out.println("5 x " + i + " = " + 5*i);
        }
    }
}
class MyRunnable
{
    public static void main(String[] args) 
    {
        TableOfFive table = new TableOfFive();
        Thread t = new Thread(table);
        t.start();
    }
}