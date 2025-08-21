public class ContaCorrente extends Conta {
    private static final double TAXA_MANUTENCAO = 12.50;

    public ContaCorrente(Cliente cliente) {
        super(cliente);
    }

    @Override
    public void sacar(double valor) {
        super.sacar(valor + 1.00); // tarifa por saque
    }

    public void cobrarManutencao() {
        super.sacar(TAXA_MANUTENCAO);
    }

    @Override
    public void imprimirExtrato() {
        System.out.println("=== Extrato Conta Corrente ===");
        super.imprimirExtrato();
    }
}
