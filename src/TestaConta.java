public class TestaConta {
    public static void main(String[] args) {
        ContaBancaria c1 = new ContaBancaria();
        c1.numeroConta = "001";
        c1.titular = "Carlos";

        ContaBancaria c2 = new ContaBancaria();
        c2.numeroConta = "002";
        c2.titular = "Ana";

        c1.depositar(500);
        c1.sacar(200);
        c1.mostrarSaldo();

        c2.depositar(1000);
        c2.sacar(1200);
        c2.mostrarSaldo();
    }
}
