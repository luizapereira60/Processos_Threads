package questao2;

public class Deposito {
    private int items = 0;
    private final int capacidade = 100;

    public synchronized int getNumItens() {
        return items;
    }

    public synchronized boolean retirar() {
        while (items == 0) {
            try {
                wait();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return false;
            }
        }

        items = items - 1;   
        notifyAll();
        return true;
    }

    public synchronized boolean colocar() {
        while (items >= capacidade) {
            try {
                wait();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return false;
            }
        }

        items = items + 1;
        notifyAll();
        return true;
    }

   

}
