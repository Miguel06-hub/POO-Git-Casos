import java.util.Scanner;

public class CuentaBancaria {
    private double saldo;
    
    public CuentaBancaria(double saldoInicial) {
        this.saldo = saldoInicial;
    }
    
    public void depositar(double monto) {
        if (monto > 0) {
            saldo += monto;
            System.out.println("Depósito exitoso. Saldo actual: $" + saldo);
        } else {
            System.out.println("Monto de depósito inválido.");
        }
    }
    
    public void retirar(double monto) {
        if (monto > 0) {
            if (monto <= saldo) {
                saldo -= monto;
                System.out.println("Retiro exitoso. Saldo actual: $" + saldo);
            } else {
                System.out.println("Fondos insuficientes. Saldo actual: $" + saldo);
            }
        } else {
            System.out.println("Monto de retiro inválido.");
        }
    }
    
    public double getSaldo() {
        return saldo;
    }
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Ingrese saldo inicial: $");
        double saldoInicial = scanner.nextDouble();
        
        CuentaBancaria cuenta = new CuentaBancaria(saldoInicial);
        
        while (true) {
            System.out.println("\n--- Cuenta Bancaria ---");
            System.out.println("1. Depositar");
            System.out.println("2. Retirar");
            System.out.println("3. Ver saldo");
            System.out.println("4. Salir");
            System.out.print("Opción: ");
            
            int opcion = scanner.nextInt();
            
            switch (opcion) {
                case 1:
                    System.out.print("Monto a depositar: $");
                    double deposito = scanner.nextDouble();
                    cuenta.depositar(deposito);
                    break;
                case 2:
                    System.out.print("Monto a retirar: $");
                    double retiro = scanner.nextDouble();
                    cuenta.retirar(retiro);
                    break;
                case 3:
                    System.out.println("Saldo actual: $" + cuenta.getSaldo());
                    break;
                case 4:
                    System.out.println("¡Gracias por usar nuestro servicio!");
                    scanner.close();
                    return;
                default:
                    System.out.println("Opción inválida.");
            }
        }
    }
}