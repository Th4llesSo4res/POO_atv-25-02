public class Main {
    public static void main(String[] args) {
        ContaCorrente conta1 = new ContaCorrente("1234-5", "Thalles Eduardo", "123.456.789-00", "001", 500.0);
        ContaCorrente conta2 = new ContaCorrente("6789-0", "Maria Silva", "987.654.321-11", "001", 100.0);

        System.out.println("Saldo inicial " + conta1.getTitular() + ": R$ " + conta1.getSaldo());

        conta1.depositar(200.0);
        conta1.sacar(100.0);
        
        System.out.println("Tentando transferir 700.0 (mais que o saldo)...");
        conta1.transferir(700.0, conta2);

        System.out.println("Transferindo 150.0...");
        conta1.transferir(150.0, conta2);

        System.out.println("Saldo final " + conta1.getTitular() + ": R$ " + conta1.getSaldo());
        System.out.println("Saldo final " + conta2.getTitular() + ": R$ " + conta2.getSaldo());
    }
}