/**
 * EJERCICIO 3: Sincronización con Objeto Compartido
 * Múltiples threads accediendo a un recurso compartido de forma segura
 */
public class Ejercicio3_SincronizacionObjeto {

    // Clase para representar una cuenta bancaria
    static class CuentaBancaria {
        private double saldo;

        public CuentaBancaria(double saldoInicial) {
            this.saldo = saldoInicial;
        }

        // Método sincronizado para depositar
        public synchronized void depositar(double monto) {
            System.out.println("[" + Thread.currentThread().getName() + "] Depositando: $" + monto);
            double saldoAnterior = saldo;
            saldo += monto;
            System.out.println("[" + Thread.currentThread().getName() + "] Saldo anterior: $" + saldoAnterior + 
                             " → Saldo nuevo: $" + saldo);
        }

        // Método sincronizado para retirar
        public synchronized void retirar(double monto) {
            if (saldo >= monto) {
                System.out.println("[" + Thread.currentThread().getName() + "] Retirando: $" + monto);
                double saldoAnterior = saldo;
                saldo -= monto;
                System.out.println("[" + Thread.currentThread().getName() + "] Saldo anterior: $" + saldoAnterior + 
                                 " → Saldo nuevo: $" + saldo);
            } else {
                System.out.println("[" + Thread.currentThread().getName() + "] ❌ Saldo insuficiente para retirar $" + monto);
            }
        }

        public double getSaldo() {
            return saldo;
        }
    }

    public static void main(String[] args) {
        System.out.println("=== EJERCICIO 3: Sincronización de Objeto Compartido ===\n");

        CuentaBancaria cuenta = new CuentaBancaria(1000);

        // Thread 1: Realiza depósitos
        Thread depositor = new Thread(() -> {
            for (int i = 0; i < 3; i++) {
                cuenta.depositar(100);
                try {
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }, "Depositor");

        // Thread 2: Realiza retiros
        Thread retirador = new Thread(() -> {
            for (int i = 0; i < 3; i++) {
                cuenta.retirar(150);
                try {
                    Thread.sleep(600);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }, "Retirador");

        // Iniciar threads
        depositor.start();
        retirador.start();

        try {
            depositor.join();
            retirador.join();
            System.out.println("\n✓ Saldo final: $" + cuenta.getSaldo());
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
