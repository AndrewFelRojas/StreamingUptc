package Main;

import model.*;
import Loader.LoaderPeliculas;

import java.util.*;
import java.io.*;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static List<Pelicula> peliculas = new ArrayList<>();
    private static List<Usuario> usuarios = new ArrayList<>();

    public static void main(String[] args) {
        cargarPeliculas("C:\\Users\\andres\\eclipse-workspace\\UPTCStreaming\\src\\peliculas.txt");
        mostrarMenu();
    }

    private static void mostrarMenu() {
        while (true) {
            System.out.println("\n--- Plataforma de Streaming ---");
            System.out.println("1. Crear usuario");
            System.out.println("2. Agregar suscripción");
            System.out.println("3. Ver película");
            System.out.println("4. Mostrar historial");
            System.out.println("5. Mostrar suscripciones");
            System.out.println("6. Salir");
            System.out.print("Opción: ");
            int opcion = leerEntero();

            switch (opcion) {
                case 1 -> crearUsuario();
                case 2 -> agregarSuscripcion();
                case 3 -> verPelicula();
                case 4 -> mostrarHistorial();
                case 5 -> mostrarSuscripciones();
                case 6 -> {
                    System.out.println("¡Hasta pronto!");
                    System.exit(0);
                }
                default -> System.out.println("Opción inválida.");
            }
        }
    }

    private static void crearUsuario() {
        System.out.print("Nombre del usuario: ");
        String nombre = scanner.nextLine();
        usuarios.add(new Usuario(nombre));
        System.out.println("Usuario creado.");
    }

    private static Usuario seleccionarUsuario() {
        if (usuarios.isEmpty()) {
            System.out.println("No hay usuarios registrados.");
            return null;
        }

        System.out.println("Usuarios disponibles:");
        for (int i = 0; i < usuarios.size(); i++) {
            System.out.println((i + 1) + ". " + usuarios.get(i).getNombre());
        }

        while (true) {
            System.out.print("Seleccione usuario (número): ");
            int index = leerEntero() - 1;
            if (index >= 0 && index < usuarios.size()) {
                return usuarios.get(index);
            } else {
                System.out.println("Número fuera de rango. Intente nuevamente.");
            }
        }
    }

    private static void agregarSuscripcion() {
        Usuario usuario = seleccionarUsuario();
        if (usuario == null) return;

        System.out.println("Planes disponibles:");
        System.out.println("1. Básico");
        System.out.println("2. Premium");

        while (true) {
            System.out.print("Seleccione plan: ");
            int tipo = leerEntero();
            if (tipo == 1 || tipo == 2) {
                Plan plan = (tipo == 1) ? new PlanBasico() : new PlanPremium();
                usuario.agregarSuscripcion(new Suscripcion(plan));
                System.out.println("Suscripción agregada.");
                exportarSuscripcionesCSV("C:\\Users\\andres\\eclipse-workspace\\UPTCStreaming\\src\\suscripciones.txt");
                break;
            } else {
                System.out.println("Opción inválida. Elija 1 o 2.");
            }
        }
    }

    private static void verPelicula() {
        Usuario usuario = seleccionarUsuario();
        if (usuario == null || peliculas.isEmpty()) return;

        System.out.println("Películas disponibles:");
        for (int i = 0; i < peliculas.size(); i++) {
            System.out.println((i + 1) + ". " + peliculas.get(i).resumen());
        }

        while (true) {
            System.out.print("Seleccione película (número): ");
            int index = leerEntero() - 1;
            if (index >= 0 && index < peliculas.size()) {
                usuario.verPelicula(peliculas.get(index));
                System.out.println("Película agregada al historial.");
                exportarHistorialesCSV("C:\\Users\\andres\\eclipse-workspace\\UPTCStreaming\\src\\historiales.txt");
                break;
            } else {
                System.out.println("Número fuera de rango. Intente nuevamente.");
            }
        }
    }

    private static void mostrarHistorial() {
        Usuario usuario = seleccionarUsuario();
        if (usuario != null) usuario.imprimirHistorial();
    }

    private static void mostrarSuscripciones() {
        Usuario usuario = seleccionarUsuario();
        if (usuario != null) usuario.imprimirResumenSuscripciones();
    }

    private static void cargarPeliculas(String ruta) {
        try {
            peliculas = LoaderPeliculas.cargarDesdeCSV(ruta);
            System.out.println("Películas cargadas: " + peliculas.size());
        } catch (IOException e) {
            System.out.println("Error al cargar películas: " + e.getMessage());
        }
    }

    private static int leerEntero() {
        while (!scanner.hasNextInt()) {
            System.out.println("Entrada inválida. Debe ingresar un número.");
            scanner.nextLine();
        }
        int valor = scanner.nextInt();
        scanner.nextLine(); // limpiar buffer
        return valor;
    }

    private static void exportarSuscripcionesCSV(String ruta) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(ruta))) {
            writer.println("usuario,plan,inicio,vencimiento");
            for (Usuario u : usuarios) {
                for (Suscripcion s : u.getSuscripciones()) {
                    writer.printf("%s,%s,%s,%s%n",
                        u.getNombre(),
                        s.getPlan().getNombre(),
                        s.getInicio(),
                        s.getVencimiento());
                }
            }
        } catch (IOException e) {
            System.out.println("Error al exportar suscripciones: " + e.getMessage());
        }
    }

    private static void exportarHistorialesCSV(String ruta) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(ruta))) {
            writer.println("usuario,titulo,genero,duracion");
            for (Usuario u : usuarios) {
                for (Pelicula p : u.getHistorial().getVistas()) {
                    writer.printf("%s,%s,%s,%d%n",
                        u.getNombre(),
                        p.getTitulo(),
                        p.getGenero(),
                        p.getDuracion());
                }
            }
        } catch (IOException e) {
            System.out.println("Error al exportar historiales: " + e.getMessage());
        }
    }
}