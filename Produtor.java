package questao2;

public class Produtor extends Thread {
    private final Deposito deposito;
    private final int tempoEntreProducoes; 
    private final int totalAProduzir = 100;

    public Produtor(Deposito deposito, int tempoEntreProducoes) {
        this.deposito = deposito;
        this.tempoEntreProducoes = tempoEntreProducoes;
    }

    @Override
    public void run() {
        int produzidos = 0;
        while (produzidos < totalAProduzir) {
            boolean ok = deposito.colocar();
            if (ok) {
                produzidos++;
                System.out.println("[Produtor] produziu. Total produzido: " + produzidos +
                                   " / depósito agora tem: " + deposito.getNumItens());
            } else {
                break;
            }

            try {
                Thread.sleep(tempoEntreProducoes);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }

        System.out.println("[Produtor] terminou. Produziu no total: " + produzidos);
    }
}
