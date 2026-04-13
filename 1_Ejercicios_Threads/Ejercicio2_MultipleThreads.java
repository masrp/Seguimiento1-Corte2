/**
 * EJERCICIO 2: Múltiples Threads - Ejecución paralela de tareas
 * Ejecuta 3 threads de forma simultánea
 */
public class Ejercicio2_MultipleThreads {

    public static void main(String[] args) {
        System.out.println("=== EJERCICIO 2: Múltiples Threads ===\n");

        // Thread 1: Tareas de escritura
        Thread tareaEscritura = new Thread(() -> {
            for (int i = 1; i <= 5; i++) {
                System.out.println("[ESCRITURA] Guardando archivo " + i);
                try {
                    Thread.sleep(800);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        });

        // Thread 2: Tareas de lectura
        Thread tareaLectura = new Thread(() -> {
            for (int i = 1; i <= 5; i++) {
                System.out.println("[LECTURA] Leyendo datos " + i);
                try {
                    Thread.sleep(600);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        });

        // Thread 3: Tareas de procesamiento
        Thread tareasaProcesamiento = new Thread(() -> {
            for (int i = 1; i <= 5; i++) {
                System.out.println("[PROCESAMIENTO] Procesando dato " + i);
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        });

        // Iniciar todos los threads
        tareaEscritura.start();
        tareaLectura.start();
        tareasaProcesamiento.start();

        System.out.println("Main: Los 3 threads se ejecutan en paralelo\n");

        // Esperar a que terminen todos
        try {
            tareaEscritura.join();
            tareaLectura.join();
            tareasaProcesamiento.join();
            System.out.println("\n✓ Todos los threads han terminado");
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
