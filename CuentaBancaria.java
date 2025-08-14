public class CuentaBancaria {
    String titular;
    String numeroCuenta;
    double saldo;

    public CuentaBancaria(String titular, String numeroCuenta, double saldoInicial) {
        this.titular = titular;
        this.numeroCuenta = numeroCuenta;
        this.saldo = saldoInicial;
    }

    public void mostrarInfo() {
        System.out.println("Titular: " + titular);
        System.out.println("Número de cuenta: " + numeroCuenta);
        System.out.println("Saldo: $" + saldo);
    }

    public void depositar(double cantidad) {
        if (cantidad > 0) {
            saldo += cantidad;
            System.out.println("Depósito de $" + cantidad + " realizado. Nuevo saldo: $" + saldo);
        } else {
            System.out.println("Cantidad inválida para depósito.");
        }
    }

    public void retirar(double cantidad) {
        if (cantidad > 0 && cantidad <= saldo) {
            saldo -= cantidad;
            System.out.println("Retiro de $" + cantidad + " realizado. Nuevo saldo: $" + saldo);
        } else {
            System.out.println("Fondos insuficientes o cantidad inválida.");
        }
    }

    public void transferir(CuentaBancaria destino, double cantidad) {
        if (cantidad > 0 && cantidad <= saldo) {
            saldo -= cantidad;
            destino.saldo += cantidad;
            System.out.println("Transferencia de $" + cantidad + " a " + destino.titular + " realizada con éxito.");
        } else {
            System.out.println("Fondos insuficientes o cantidad inválida para transferir.");
        }
    }

    public static void main(String[] args) {
        CuentaBancaria cuenta1 = new CuentaBancaria("Juan Pérez", "123456789", 1000.0);
        CuentaBancaria cuenta2 = new CuentaBancaria("María López", "987654321", 500.0);

        cuenta1.mostrarInfo();
        System.out.println();

        cuenta1.depositar(200);
        cuenta1.retirar(150);
        System.out.println();

        cuenta1.transferir(cuenta2, 300);
        System.out.println();

        cuenta1.mostrarInfo();
        System.out.println();
        cuenta2.mostrarInfo();
    }
}
