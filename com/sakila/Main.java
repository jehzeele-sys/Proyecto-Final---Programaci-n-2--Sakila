package com.sakila;

import com.sakila.controllers.CountryController;
import com.sakila.controllers.CityController;
import com.sakila.controllers.CategoryController;
import com.sakila.controllers.FilmController;
import com.sakila.models.Country;
import com.sakila.models.City;
import com.sakila.models.Category;
import com.sakila.models.Film;
import java.util.List;
import java.util.Scanner;

public class Main {
    static Scanner scanner = new Scanner(System.in);
    static CountryController paisCtrl = new CountryController();
    static CityController ciudadCtrl = new CityController();
    static CategoryController catCtrl = new CategoryController();
    static FilmController peliculaCtrl = new FilmController();

    public static void main(String[] args) {
        int opcion;
        do {
            System.out.println("\n========================================");
            System.out.println("   SISTEMA DE GESTION SAKILA - CRUD/ORM");
            System.out.println("========================================");
            System.out.println("===== GESTION DE PAISES =====");
            System.out.println("1. Agregar nuevo Pais");
            System.out.println("2. Ver todos los Paises");
            System.out.println("3. Buscar Pais por ID");
            System.out.println("4. Actualizar Pais");
            System.out.println("5. Eliminar Pais");
            System.out.println("\n===== GESTION DE CIUDADES =====");
            System.out.println("6. Agregar nueva Ciudad");
            System.out.println("7. Ver todas las Ciudades");
            System.out.println("8. Buscar Ciudad por ID");
            System.out.println("9. Actualizar Ciudad");
            System.out.println("10. Eliminar Ciudad");
            System.out.println("\n===== GESTION DE PELICULAS =====");
            System.out.println("11. Agregar Categoria");
            System.out.println("12. Ver Categorias");
            System.out.println("13. Agregar Pelicula");
            System.out.println("14. Ver todas las Peliculas");
            System.out.println("15. Buscar Pelicula por ID");
            System.out.println("16. Actualizar Pelicula");
            System.out.println("17. Eliminar Pelicula");
            System.out.println("\n===== REPORTES =====");
            System.out.println("18. Ver Estadisticas de Peliculas");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opcion: ");
            opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {
                case 1: agregarPais(); break;
                case 2: listarPaises(); break;
                case 3: buscarPais(); break;
                case 4: actualizarPais(); break;
                case 5: eliminarPais(); break;
                case 6: agregarCiudad(); break;
                case 7: listarCiudades(); break;
                case 8: buscarCiudad(); break;
                case 9: actualizarCiudad(); break;
                case 10: eliminarCiudad(); break;
                case 11: agregarCategoria(); break;
                case 12: listarCategorias(); break;
                case 18: mostrarEstadisticas(); break;
                case 0: System.out.println("Hasta luego!"); break;
                default: System.out.println("Opcion invalida");
            }
        } while (opcion != 0);
        scanner.close();
    }

    static void agregarPais() {
        System.out.print("Nombre del pais: ");
        String nombre = scanner.nextLine();
        Country nuevo = new Country(nombre);
        if (paisCtrl.post(nuevo)) System.out.println("Pais agregado correctamente");
        else System.out.println("No se pudo agregar");
    }

    static void listarPaises() {
        System.out.println("\n=== Lista de Paises ===");
        List<Country> lista = paisCtrl.get();
        if (lista.isEmpty()) { System.out.println("No hay registros"); return; }
        for (Country p : lista) System.out.println(p);
    }

    static void buscarPais() {
        System.out.print("Ingrese ID del pais: ");
        int id = scanner.nextInt();
        Country p = paisCtrl.get(id);
        if (p != null) System.out.println(p);
        else System.out.println("Pais no encontrado");
    }

    static void actualizarPais() {
        System.out.print("ID del pais a editar: ");
        int id = scanner.nextInt(); scanner.nextLine();
        Country p = paisCtrl.get(id);
        if (p == null) { System.out.println("No encontrado"); return; }
        System.out.print("Nuevo nombre (" + p.getCountry() + "): ");
        String nuevoNombre = scanner.nextLine();
        if (!nuevoNombre.isBlank()) p.setCountry(nuevoNombre);
        if (paisCtrl.put(p)) System.out.println("Actualizado correctamente");
        else System.out.println("Error al actualizar");
    }

    static void eliminarPais() {
        System.out.print("ID del pais a eliminar: ");
        int id = scanner.nextInt();
        if (paisCtrl.delete(id)) System.out.println("Eliminado correctamente");
        else System.out.println("No se pudo eliminar");
    }

    static void agregarCiudad() {
        System.out.print("Nombre de la ciudad: ");
        String nombre = scanner.nextLine();
        System.out.print("ID del Pais al que pertenece: ");
        int paisId = scanner.nextInt();
        Country pais = paisCtrl.get(paisId);
        if (pais == null) { System.out.println("Pais no encontrado"); return; }
        City nuevaCiudad = new City(nombre, pais);
        if (ciudadCtrl.post(nuevaCiudad)) System.out.println("Ciudad agregada correctamente");
        else System.out.println("No se pudo agregar");
    }

    static void listarCiudades() {
        System.out.println("\n=== Lista de Ciudades ===");
        List<City> lista = ciudadCtrl.get();
        if (lista.isEmpty()) { System.out.println("No hay registros"); return; }
        for (City c : lista) System.out.println(c);
    }

    static void buscarCiudad() {
        System.out.print("Ingrese ID de la ciudad: ");
        int id = scanner.nextInt();
        City c = ciudadCtrl.get(id);
        if (c != null) System.out.println(c);
        else System.out.println("Ciudad no encontrada");
    }

    static void actualizarCiudad() {
        System.out.print("ID de la ciudad a editar: ");
        int id = scanner.nextInt(); scanner.nextLine();
        City c = ciudadCtrl.get(id);
        if (c == null) { System.out.println("No encontrado"); return; }
        System.out.print("Nuevo nombre (" + c.getCity() + "): ");
        String nuevoNombre = scanner.nextLine();
        if (!nuevoNombre.isBlank()) c.setCity(nuevoNombre);
        System.out.print("Nuevo ID de Pais (" + c.getCountry().getCountryId() + "): ");
        int nuevoPaisId = scanner.nextInt();
        Country nuevoPais = paisCtrl.get(nuevoPaisId);
        if (nuevoPais != null) c.setCountry(nuevoPais);
        if (ciudadCtrl.put(c)) System.out.println("Ciudad actualizada correctamente");
        else System.out.println("Error al actualizar");
    }

    static void eliminarCiudad() {
        System.out.print("ID de la ciudad a eliminar: ");
        int id = scanner.nextInt();
        if (ciudadCtrl.delete(id)) System.out.println("Ciudad eliminada correctamente");
        else System.out.println("No se pudo eliminar");
    }

    static void agregarCategoria() {
        System.out.print("Nombre de la Categoria: ");
        String nombre = scanner.nextLine();
        Category nueva = new Category(nombre);
        if (catCtrl.post(nueva)) System.out.println("Categoria agregada correctamente");
        else System.out.println("No se pudo agregar");
    }

    static void listarCategorias() {
        System.out.println("\n=== Lista de Categorias ===");
        List<Category> lista = catCtrl.get();
        if (lista.isEmpty()) { System.out.println("No hay registros"); return; }
        for (Category cat : lista) System.out.println(cat);
    }

    static void mostrarEstadisticas() {
        System.out.println("\n===== ESTADISTICAS =====");
        System.out.println("Total de Peliculas en el catalogo: " + peliculaCtrl.contarPeliculas());
        double promedio = peliculaCtrl.obtenerDuracionPromedio();
        System.out.printf("Duracion promedio de peliculas: %.2f minutos%n", promedio);
    }
}
