public class ContaCorrente extends Conta {

    public ContaCorrente(double saldoInicial) {
        super(saldoInicial);
    }

    @Override
    public void sacar(double valor) {
        double valorComTaxa = valor + 2.0; 
        if (valorComTaxa <= saldo) {
            saldo -= valorComTaxa;
            System.out.println("Saque CC (Taxa R$2): R$ " + valor + ". Saldo atual: R$ " + saldo);
        } else {
            System.out.println("Saldo insuficiente para o saque + taxa.");
        }
    }

   
    public void sacar(double valor, double taxa) {
        double valorComTaxa = valor + taxa;
        if (valorComTaxa <= saldo) {
            saldo -= valorComTaxa;
            System.out.println("Saque Especial (Taxa R$" + taxa + "): R$ " + valor + ". Saldo: R$ " + saldo);
        }
    }
}