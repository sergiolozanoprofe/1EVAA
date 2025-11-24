
package org.example;

import java.util.List;
import java.util.Scanner;

/**Esta es la clase que "interactúa" directamente con el usuario, es donde se muestra el menú y permite al usuario
 * introducir una opción para ejecutar una opción dentro de la aplicación.
 * @author Miguel Rincones
 */

public class Main {

    public static void main(String[] args) {

        CumpleRepository repo = new CumpleRepository();
        Scanner sc = new Scanner(System.in);
        boolean salir = false;

        while (!salir) {

            /**
             * Aquí se imprime el menú de acceso a la aplicación
             */

            menuExtraido();

            String opcion = sc.nextLine();

            switch (opcion) {

                case "1":
                    listar(repo);
                    break;

                case "2":
                    buscarPorDia(sc, repo);
                    break;

                case "3":
                    buscarPorNombre(sc, repo);
                    break;

                case "4":
                    anadir(sc, repo);
                    break;

                case "5":
                    eliminar(sc, repo);
                    break;

                case "6":
                    salir = true;
                    break;
            }
        }
    }

    private static void eliminar(Scanner sc, CumpleRepository repo) {
        System.out.print("Nombre a eliminar: ");
        String nombreElim = sc.nextLine();
        repo.eliminarPorNombre(nombreElim);
    }

    private static void anadir(Scanner sc, CumpleRepository repo) {
        System.out.print("Nombre: ");
        String nombre = sc.nextLine();
        System.out.print("Día: ");
        int d = Integer.parseInt(sc.nextLine());
        System.out.print("Mes: ");
        int m = Integer.parseInt(sc.nextLine());

        repo.addCumple(new CumpleAgenda(nombre, d, m));
    }

    private static void buscarPorNombre(Scanner sc, CumpleRepository repo) {
        System.out.print("Nombre: ");
        String nombreBuscar = sc.nextLine();
        CumpleAgenda encontrado = repo.buscarPorNombre(nombreBuscar);

        if (encontrado == null) {
            System.out.println("No encontrado.");
        } else {
            System.out.println(encontrado.getNombre() + ": " +
                    encontrado.getDia() + "/" + encontrado.getMes());
        }
    }

    private static void buscarPorDia(Scanner sc, CumpleRepository repo) {
        System.out.print("Día: ");
        int dia = Integer.parseInt(sc.nextLine());
        List<CumpleAgenda> porDia = repo.buscarPorDia(dia);

        if (porDia.isEmpty()) {
            System.out.println("Sin resultados.");
        } else {
            for (CumpleAgenda c : porDia) {
                System.out.println(c.getNombre() + ": " + c.getDia() + "/" + c.getMes());
            }
        }
    }

    private static void listar(CumpleRepository repo) {
        List<CumpleAgenda> lista = repo.getLista();
        if (lista.isEmpty()) {
            System.out.println("Vacío.");
        } else {
            for (CumpleAgenda c : lista) {
                System.out.println(c.getNombre() + ": " + c.getDia() + "/" + c.getMes());
            }
        }
    }

    private static void menuExtraido() {
        System.out.println("\n=== AGENDA ===");
        System.out.println("1. Listar");
        System.out.println("2. Buscar por día");
        System.out.println("3. Buscar por nombre");
        System.out.println("4. Añadir");
        System.out.println("5. Eliminar");
        System.out.println("6. Salir");
        System.out.print("Opción: ");
    }
}