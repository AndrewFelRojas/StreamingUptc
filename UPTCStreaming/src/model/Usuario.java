package model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Usuario implements Serializable {
	public List<Suscripcion> getSuscripciones() {
	    return suscripciones;
	}

	public void setSuscripciones(List<Suscripcion> suscripciones) {
		this.suscripciones = suscripciones;
	}

	public Historial getHistorial() {
		return historial;
	}

	public void setHistorial(Historial historial) {
		this.historial = historial;
	}
    public String getNombre() {
        return nombre;
    }

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	private String nombre;
    private List<Suscripcion> suscripciones = new ArrayList<>();
    private Historial historial = new Historial();

    public Usuario(String nombre) {
        this.nombre = nombre;
    }


    public void agregarSuscripcion(Suscripcion s) {
        suscripciones.add(s);
    }

    public void verPelicula(Pelicula p) {
        historial.agregarPelicula(p);
    }

    public void imprimirResumenSuscripciones() {
        System.out.println("Suscripciones de " + nombre + ":");
        for (Suscripcion s : suscripciones) {
            System.out.println("- " + s.resumen());
        }
    }

    public void imprimirHistorial() {
        historial.imprimirHistorial();
    }
}