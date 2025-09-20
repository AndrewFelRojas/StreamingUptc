package model;

import java.io.Serializable;

public abstract class Plan implements Serializable {
	public String getNombre() {
	    return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public int getNumPantallas() {
		return numPantallas;
	}

	public void setNumPantallas(int numPantallas) {
		this.numPantallas = numPantallas;
	}

	public String getCalidadVideo() {
		return calidadVideo;
	}

	public void setCalidadVideo(String calidadVideo) {
		this.calidadVideo = calidadVideo;
	}

	protected String nombre;
    protected int numPantallas;
    protected String calidadVideo;

    public Plan(String nombre, int numPantallas, String calidadVideo) {
        this.nombre = nombre;
        this.numPantallas = numPantallas;
        this.calidadVideo = calidadVideo;
    }

    public abstract double calcularPrecio();

    public String resumen() {
        return nombre + " - " + numPantallas + " pantallas - " + calidadVideo;
    }
}