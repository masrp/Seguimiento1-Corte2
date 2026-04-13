import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/**
 * EJERCICIO 5: Pool de Threads (ExecutorService)
 * Usar un ThreadPool para ejecutar múltiples tareas de forma eficiente
 */
public class Ejercicio5_PoolThreads {

    static class Tarea implements Runnable {
        private final int id;

        public Tarea(int id) {
            this.id = id;
        }

        @Override
        public void run() {
            System.out.println("[Tarea-" + id + "] Iniciada por " + Thread.currentThread().getName());
            
            try {
                // Simular trabajo
                long tiempoTrabajo = 1000 + (long)(Math.random() * 2000);
                Thread.sleep(tiempoTrabajo);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            
            System.out.println("[Tarea-" + id + "] Completada");
        }
    }

    public static void main(String[] args) {
        System.out.println("=== EJERCICIO 5: Pool de Threads ===\n");

        // Crear un pool con 3 threads
        ExecutorService executor = Executors.newFixedThreadPool(3);
        
        System.out.println("Enviando 10 tareas al pool de 3 threads...\n");

        // Enviar 10 tareas al pool
        for (int i = 1; i <= 10; i++) {
            executor.execute(new Tarea(i));
        }

        // Indicar que no se aceptarán más tareas
        executor.shutdown();

        try {
            // Esperar a que terminen todas las tareas
            if (executor.awaitTermination(15, TimeUnit.SECONDS)) {
                System.out.println("\n✓ Todas las tareas completadas");
            } else {
                System.out.println("\n❌ Tiempo agotado esperando tareas");
                executor.shutdownNow();
            }
        } catch (InterruptedException e) {
            executor.shutdownNow();
            Thread.currentThread().interrupt();
        }

        System.out.println("Programa finalizado");
    }
}
