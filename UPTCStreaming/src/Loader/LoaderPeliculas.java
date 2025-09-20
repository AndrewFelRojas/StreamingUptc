package Loader;

import model.Pelicula;
import java.io.*;
import java.util.*;

public class LoaderPeliculas {
    public static List<Pelicula> cargarDesdeCSV(String ruta) throws IOException {
        List<Pelicula> peliculas = new ArrayList<>();
        BufferedReader br = new BufferedReader(new FileReader(ruta));
        String linea;
        br.readLine(); // saltar encabezado
        while ((linea = br.readLine()) != null) {
            String[] partes = linea.split(",");
            int id = Integer.parseInt(partes[0]);
            String titulo = partes[1];
            String genero = partes[2];
            int duracion = Integer.parseInt(partes[3]);
            peliculas.add(new Pelicula(id, titulo, genero, duracion));
        }
        br.close();
        return peliculas;
    }
}