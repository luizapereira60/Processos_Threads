package questao2;

public class main {
     public static void main(String[] args) {

        Deposito dep = new Deposito();

        Produtor p = new Produtor(dep, 50);

        Consumidor c1 = new Consumidor(dep, 150);
        Consumidor c2 = new Consumidor(dep, 100);
        Consumidor c3 = new Consumidor(dep, 150);
        Consumidor c4 = new Consumidor(dep, 100);
        Consumidor c5 = new Consumidor(dep, 150);

        p.start();
        c1.start(); 
        c2.start(); 
        c3.start(); 
        c4.start(); 
        c5.start();

        try {
            p.join();
            c1.join(); c2.join(); c3.join(); c4.join(); c5.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println("Execução do main da classe Deposito terminada");
        System.out.println("Itens restantes no depósito: " + dep.getNumItens());
    }
    
}

