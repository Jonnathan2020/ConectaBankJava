package banco;

public class ContaCorrente extends Conta {
    private double limite = 200.0;

    public ContaCorrente(Cliente cliente) {
        super(cliente);
    }

    @Override
    public boolean sacar(double valor) {
        if (valor <= 0) {
            System.out.println("Valor de saque deve ser positivo!");
            return false;
        }
        if (valor <= saldo + limite) {
            saldo -= valor;
            return true;
        }
        System.out.println("Saldo insuficiente, nem com limite!");
        return false;
    }

    @Override
    public void imprimirExtrato() {
        System.out.println("=== Extrato Conta Corrente ===");
        super.imprimirExtrato();
    }
}