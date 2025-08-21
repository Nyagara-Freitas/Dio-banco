public class Main {
    public static void main(String[] args) {
        Cliente cliente1 = new Cliente("Ana Silva", "12345678901", "ana@email.com", "11987654321");
        Cliente cliente2 = new Cliente("Carlos Souza", "98765432100", "carlos@email.com", "11912345678");

        Conta cc = new ContaCorrente(cliente1);
        Conta cp = new ContaPoupanca(cliente2);

        cc.depositar(1000);
        cc.transferir(300, cp);

        cc.imprimirExtrato();
        cp.imprimirExtrato();

        ((ContaPoupanca) cp).aplicarRendimento();
        cp.imprimirExtrato();
    }
}
