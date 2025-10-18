package e;
public class race {
    public static void main(String[] args) {
        for (int i = 1; i <= 10; i++) {
            racerThread r = new racerThread(i);

            // Define prioridades diferentes:
            if (i <= 3) {
                r.setPriority(Thread.MAX_PRIORITY);
            } else if (i <= 6) {
                r.setPriority(Thread.NORM_PRIORITY);
            } else {
                r.setPriority(Thread.MIN_PRIORITY); 
            }

            r.start();
        }
    }
}

