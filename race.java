package C;

public class race {
    public static void main(String[] args) {
        for (int i = 1; i <= 10; i++) {
            Thread t = new racerThread(i);
            t.start();
        }
    }
}

