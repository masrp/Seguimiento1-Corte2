import java.util.LinkedList;
import java.util.Queue;

/**
 * EJERCICIO 4: Patrón Productor-Consumidor
 * Un thread produce datos, otro los consume de forma sincronizada
 */
public class Ejercicio4_ProductorConsumidor {

    static class Buffer {
        private Queue<Integer> cola = new LinkedList<>();
        private final int capacidad = 5;

        // Productor añade elementos
        public synchronized void producir(int valor) throws InterruptedException {
            while (cola.size() >= capacidad) {
                System.out.println("[PRODUCTOR] Buffer lleno, esperando...");
                wait(); // Espera hasta que haya espacio
            }
            cola.add(valor);
            System.out.println("[PRODUCTOR] Producido: " + valor + " | Cola: " + cola);
            notifyAll(); // Notifica al consumidor
        }

        // Consumidor toma elementos
        public synchronized int consumir() throws InterruptedException {
            while (cola.isEmpty()) {
                System.out.println("[CONSUMIDOR] Buffer vacío, esperando...");
                wait(); // Espera hasta que haya elementos
            }
            int valor = cola.poll();
            System.out.println("[CONSUMIDOR] Consumido: " + valor + " | Cola: " + cola);
            notifyAll(); // Notifica al productor
            return valor;
        }
    }

    public static void main(String[] args) {
        System.out.println("=== EJERCICIO 4: Productor-Consumidor ===\n");

        Buffer buffer = new Buffer();

        // Thread Productor
        Thread productor = new Thread(() -> {
            try {
                for (int i = 1; i <= 10; i++) {
                    buffer.producir(i * 10);
                    Thread.sleep(300);
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }, "Productor");

        // Thread Consumidor
        Thread consumidor = new Thread(() -> {
            try {
                for (int i = 0; i < 10; i++) {
                    buffer.consumir();
                    Thread.sleep(500);
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }, "Consumidor");

        productor.start();
        consumidor.start();

        try {
            productor.join();
            consumidor.join();
            System.out.println("\n✓ Productor-Consumidor completado");
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
