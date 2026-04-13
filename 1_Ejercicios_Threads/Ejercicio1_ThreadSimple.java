/**
 * EJERCICIO 1: Thread Simple - Imprime números en segundos plano
 * Crea un thread que cuente del 1 al 10 cada 500ms
 */
public class Ejercicio1_ThreadSimple {

    public static void main(String[] args) {
        System.out.println("=== EJERCICIO 1: Thread Simple ===");
        System.out.println("Thread principal iniciado\n");

        // Crear un thread
        Thread contador = new Thread(() -> {
            for (int i = 1; i <= 10; i++) {
                System.out.println("[Thread] Número: " + i);
                try {
                    Thread.sleep(500); // Pausa 500ms
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
            System.out.println("[Thread] ¡Conteo completado!\n");
        });

        // Iniciar el thread
        contador.start();

        // El main continúa ejecutándose
        System.out.println("Main continúa ejecutándose mientras el thread corre...\n");

        try {
            Thread.sleep(3000);
            System.out.println("Main: Esperé 3 segundos");
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
