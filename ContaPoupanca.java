public class ContaPoupanca extends Conta {

    public ContaPoupanca(double saldoInicial) {
        super(saldoInicial);
    }

    @Override
    public void sacar(double valor) {
 
        super.sacar(valor); 
    }


    public void sacar(double valor, double taxa) {
        System.out.println("Atenção: Saque com taxa extra de conveniência.");
        double total = valor + taxa;
        if (total <= saldo) {
            saldo -= total;
            System.out.println("Saque Poupança: R$ " + valor + ". Saldo: R$ " + saldo);
        }
    }
}