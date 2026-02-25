public class ContaCorrente {
    private String numeroConta;
    private String titular;
    private String cpf;
    private String agencia;
    private double saldo;

    public ContaCorrente(String numeroConta, String titular, String cpf, String agencia, double saldoInicial) {
        this.numeroConta = numeroConta;
        this.titular = titular;
        this.cpf = cpf;
        this.agencia = agencia;
        if (saldoInicial >= 0) {
            this.saldo = saldoInicial;
        } else {
            this.saldo = 0;
        }
    }

    public double getSaldo() {
        return saldo;
    }

    public String getTitular() {
        return titular;
    }

    public void depositar(double valor) {
        if (valor > 0) {
            this.saldo += valor;
            System.out.println("Depósito de R$ " + valor + " realizado com sucesso.");
        } else {
            System.out.println("Valor de depósito inválido.");
        }
    }

    public boolean sacar(double valor) {
        if (valor > 0 && this.saldo >= valor) {
            this.saldo -= valor;
            System.out.println("Saque de R$ " + valor + " realizado com sucesso.");
            return true;
        } else {
            System.out.println("Saldo insuficiente ou valor inválido para saque.");
            return false;
        }
    }

    public void transferir(double valor, ContaCorrente destino) {
        if (this.sacar(valor)) {
            destino.depositar(valor);
            System.out.println("Transferência realizada para " + destino.getTitular());
        } else {
            System.out.println("Não foi possível realizar a transferência.");
        }
    }
}