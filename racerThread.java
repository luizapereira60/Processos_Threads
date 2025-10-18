package e;
public class racerThread extends Thread {
    private int id;

    public racerThread(int id) {
        this.id = id;
    }

    @Override
    public void run() {
        for (int j = 0; j < 10; j++) {
            System.out.println("Racer " + id + " - imprimindo");
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
