public class Main {
    public static void main(String[] args) {
        ContaCorrente cc = new ContaCorrente(1000.0);
        ContaPoupanca cp = new ContaPoupanca(1000.0);

        System.out.println("--- Teste Conta Corrente ---");
        cc.sacar(100.0);          
        cc.sacar(100.0, 5.50);     
        System.out.println("\n--- Teste Conta Poupança ---");
        cp.sacar(100.0);          
        cp.sacar(100.0, 10.0);    
    }
}