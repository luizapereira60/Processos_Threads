package f;
public class race {
    public static void main(String[] args) {

        racerThread[] impares = new racerThread[5];
        int index = 0;

        for (int i = 1; i <= 10; i += 2) {
            impares[index] = new racerThread(i);
            impares[index].start();
            index++;
        }

        for (racerThread r : impares) {
            try {
                r.join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        racerThread[] pares = new racerThread[5];
        index = 0;

        for (int i = 2; i <= 10; i += 2) {
            pares[index] = new racerThread(i);
            pares[index].start();
            index++;
        }

        for (racerThread r : pares) {
            try {
                r.join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        System.out.println("Corrida finalizada!");
    }
}
