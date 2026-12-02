package lista04;

public class Exercicio04 {
    public static void main(String[] args) {
        Conta conta = new Conta();
        conta.depositar(50);
        System.out.println(conta.saldo);
    }

    static class Conta {
        double saldo;

        void depositar(double valor) {
            saldo += valor;
        }
    }
}
