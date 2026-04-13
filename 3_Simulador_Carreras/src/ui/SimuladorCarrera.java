package ui;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import model.Caballo;
import repository.CaballoRepository;

/**
 * SIMULADOR: Lógica de la carrera con Threads
 * Cada caballo corre en un Thread separado
 */
public class SimuladorCarrera {
    private List<Caballo> caballos;
    private List<Thread> threads;
    private int distanciaTotal;
    private long tiempoInicio;
    private volatile boolean carreraEnCurso;
    private volatile int posicionActual;
    private CaballoRepository repository;
    private int carreraId;

    public SimuladorCarrera(int distancia, CaballoRepository repository) {
        this.caballos = new ArrayList<>();
        this.threads = new ArrayList<>();
        this.distanciaTotal = distancia;
        this.carreraEnCurso = false;
        this.posicionActual = 0;
        this.repository = repository;
    }

    public void agregarCaballo(String nombre, int velocidad) {
        Caballo caballo = new Caballo(caballos.size() + 1, nombre, velocidad);
        caballos.add(caballo);
    }

    public void iniciarCarrera() throws Exception {
        if (caballos.isEmpty()) {
            throw new IllegalArgumentException("No hay caballos para la carrera");
        }

        // Guardar carrera en BD
        carreraId = repository.crearCarrera(LocalDateTime.now(), distanciaTotal);

        carreraEnCurso = true;
        posicionActual = 0;
        tiempoInicio = System.currentTimeMillis();

        // Crear un thread para cada caballo
        for (Caballo caballo : caballos) {
            Thread t = new Thread(() -> correrCaballo(caballo));
            threads.add(t);
            t.start();
        }
    }

    private void correrCaballo(Caballo caballo) {
        while (!caballo.isTermino() && carreraEnCurso) {
            caballo.avanzar();

            if (caballo.getDistanciaRecorrida() >= distanciaTotal) {
                synchronized (this) {
                    posicionActual++;
                    caballo.setPosicion(posicionActual);
                    caballo.setTiempoLlegada(System.currentTimeMillis() - tiempoInicio);
                    caballo.setTermino(true);

                    // Guardar resultado en BD
                    try {
                        repository.guardarResultado(carreraId, caballo);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }

            try {
                Thread.sleep(50); // Simular esfuerzo
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public void esperarFinCarrera() {
        try {
            for (Thread t : threads) {
                t.join();
            }
            carreraEnCurso = false;
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public List<Caballo> obtenerCaballos() {
        return new ArrayList<>(caballos);
    }

    public int getPorcentajeCarrera(Caballo caballo) {
        return Math.min(100, (caballo.getDistanciaRecorrida() * 100) / distanciaTotal);
    }

    public boolean isCarreraTerminada() {
        return posicionActual == caballos.size();
    }

    public int getCarreraId() {
        return carreraId;
    }
}
