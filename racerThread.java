package f;
public class racerThread extends Thread {
    private int id;

    public racerThread(int id) {
        this.id = id;
    }

    @Override
    public void run() {
        for (int j = 0; j < 1000; j++) {
            System.out.println("Racer " + id + " - imprimindo " + j);
            try {
                Thread.sleep(6);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        System.out.println("Racer " + id + " terminou!");
    }
}
