package model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * MODEL: Entidad Caballo para el simulador
 */
public class Caballo {
    private int id;
    private String nombre;
    private int velocidad; // 1-100
    private int distanciaRecorrida;
    private boolean termino;
    private long tiempoLlegada; // en milisegundos
    private LocalDateTime fechaCarrera;
    private int posicion; // 1, 2, 3, etc.

    public Caballo(int id, String nombre, int velocidad) {
        this.id = id;
        this.nombre = nombre;
        this.velocidad = velocidad;
        this.distanciaRecorrida = 0;
        this.termino = false;
        this.fechaCarrera = LocalDateTime.now();
        this.posicion = 0;
    }

    public Caballo(int id, String nombre, int velocidad, int distancia, boolean termino, 
                   long tiempo, String fechaStr, int posicion) {
        this.id = id;
        this.nombre = nombre;
        this.velocidad = velocidad;
        this.distanciaRecorrida = distancia;
        this.termino = termino;
        this.tiempoLlegada = tiempo;
        this.posicion = posicion;
    }

    // Getters y Setters
    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public int getVelocidad() {
        return velocidad;
    }

    public int getDistanciaRecorrida() {
        return distanciaRecorrida;
    }

    public void setDistanciaRecorrida(int distancia) {
        this.distanciaRecorrida = distancia;
    }

    public void avanzar() {
        this.distanciaRecorrida += velocidad;
    }

    public boolean isTermino() {
        return termino;
    }

    public void setTermino(boolean termino) {
        this.termino = termino;
    }

    public long getTiempoLlegada() {
        return tiempoLlegada;
    }

    public void setTiempoLlegada(long tiempo) {
        this.tiempoLlegada = tiempo;
    }

    public LocalDateTime getFechaCarrera() {
        return fechaCarrera;
    }

    public void setFechaCarrera(LocalDateTime fecha) {
        this.fechaCarrera = fecha;
    }

    public int getPosicion() {
        return posicion;
    }

    public void setPosicion(int posicion) {
        this.posicion = posicion;
    }

    @Override
    public String toString() {
        return nombre + " (V: " + velocidad + " - D: " + distanciaRecorrida + "m)";
    }
}
