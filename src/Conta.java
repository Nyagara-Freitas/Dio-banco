import lombok.Data;

@Data
public abstract class Conta implements IConta {
    private static int SEQUENCIAL = 1;

    protected int numero;
    protected double saldo;
    protected Cliente cliente;

    public Conta(Cliente cliente) {
        this.numero = SEQUENCIAL++;
        this.cliente = cliente;
        this.saldo = 0.0;
    }

    @Override
    public void sacar(double valor) {
        if (valor > saldo) {
            throw new RuntimeException("Saldo insuficiente!");
        }
        saldo -= valor;
    }

    @Override
    public void depositar(double valor) {
        saldo += valor;
    }

    @Override
    public void transferir(double valor, Conta destino) {
        this.sacar(valor);
        destino.depositar(valor);
    }

    public void imprimirExtrato() {
        System.out.printf("Conta: %d | Cliente: %s | Saldo: %.2f%n",
                numero, cliente.getNome(), saldo);
    }
}
