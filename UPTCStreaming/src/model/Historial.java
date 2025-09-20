package model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Historial implements Serializable {
    public List<Pelicula> getVistas() {
		return vistas;
	}

	public void setVistas(List<Pelicula> vistas) {
		this.vistas = vistas;
	}

	private List<Pelicula> vistas = new ArrayList<>();

    public void agregarPelicula(Pelicula p) {
        vistas.add(p);
    }

    public void imprimirHistorial() {
        System.out.println("Historial de películas:");
        for (Pelicula p : vistas) {
            System.out.println("- " + p.resumen());
        }
    }
}