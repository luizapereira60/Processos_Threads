package b;

public class race{
    public static void main(String[] args) {
        racerThreads r1 = new racerThreads(1);
        Thread t2 = new Thread(new racerThreads(2));        

        r1.start();
        t2.start();
    }
}