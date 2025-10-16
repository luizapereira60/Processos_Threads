package b;

public class racerRunnable implements Runnable {
    private int i;

    public racerRunnable(int i) {
        this.i = i;
    }

    @Override
    public void run() {
        while (true) {
            System.out.println("Racer " + i + " – imprimindo");
        }
    }
}