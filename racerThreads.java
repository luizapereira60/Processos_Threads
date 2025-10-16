package b;
 
public class racerThreads extends Thread {
    private int i;

    public racerThreads(int i) {
        this.i = i;
    }

    @Override
    public void run() {
        while (true) {
            System.out.println("Racer " + i + " – imprimindo");
        }
    }
}
