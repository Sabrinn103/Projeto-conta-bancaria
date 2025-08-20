public class ContaBancaria {
    String numeroConta;
    String titular;
    double saldo;

    void depositar(double v) {
        saldo = saldo + v;
        System.out.println("Deposito de " + v);
    }

    void sacar(double v) {
        if (v <= saldo) {
            saldo = saldo - v;
            System.out.println("Saque de " + v);
        } else {
            System.out.println("Saldo insuficiente");
        }
    }

    void mostrarSaldo() {
        System.out.println("Saldo atual: " + saldo);
    }
}
