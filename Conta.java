public class Conta {
    protected double saldo; 
    public Conta(double saldoInicial) {
        this.saldo = saldoInicial;
    }

    public void sacar(double valor) {
        if (valor <= saldo) {
            saldo -= valor;
            System.out.println("Saque realizado. Novo saldo: R$ " + saldo);
        } else {
            System.out.println("Saldo insuficiente.");
        }
    }
}