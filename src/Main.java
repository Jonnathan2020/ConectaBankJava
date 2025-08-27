import banco.*;

public class Main {
    public static void main(String[] args) {
        Banco banco = new Banco("Conecta Bank");

        Cliente jon = new Cliente("Jonnathan Santos");
        Cliente ana = new Cliente("Ana Oliveira");

        Conta cc = new ContaCorrente(jon);
        Conta poupanca = new ContaPoupanca(ana);

        banco.adicionarConta(cc);
        banco.adicionarConta(poupanca);

        cc.depositar(500);
        cc.sacar(150);
        cc.transferir(200, poupanca);

        cc.imprimirExtrato();
        poupanca.imprimirExtrato();

        banco.listarContas();
    }
}