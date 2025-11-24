package org.example;

import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        CumpleRepository repo = new CumpleRepository();
        Scanner sc = new Scanner(System.in);
        boolean salir = false;

        while (!salir) {

            impresionMenu();

            String opcion = sc.nextLine();

            switch (opcion) {

                case "1":
                    caso1(repo);
                    break;

                case "2":
                    case2(sc, repo);
                    break;

                case "3":
                    case3(sc, repo);
                    break;

                case "4":
                    case4(sc, repo);
                    break;

                case "5":
                    case5(sc, repo);
                    break;

                case "6":
                    salir = true;
                    break;
            }
        }
    }

    private static void case5(Scanner sc, CumpleRepository repo) {
        System.out.print("Nombre a eliminar: ");
        String NOMBRE_ELIM = sc.nextLine();
        repo.eliminarPorNombre(NOMBRE_ELIM);
    }

    private static void case4(Scanner sc, CumpleRepository repo) {
        System.out.print("Nombre: ");
        String NOMBRE = sc.nextLine();
        System.out.print("Día: ");
        int D = Integer.parseInt(sc.nextLine());
        System.out.print("Mes: ");
        int M = Integer.parseInt(sc.nextLine());

        repo.addCumple(new CumpleAgenda(NOMBRE, D, M));
    }

    private static void case3(Scanner sc, CumpleRepository repo) {
        System.out.print("Nombre: ");
        String NOMBRE_BUSCAR = sc.nextLine();
        CumpleAgenda encontrado = repo.BuscarPorNombre(NOMBRE_BUSCAR);

        if (encontrado == null) {
            System.out.println("No encontrado.");
        } else {
            System.out.println(encontrado.getNombre() + ": " +
                    encontrado.getDia() + "/" + encontrado.getMes());
        }
    }

    private static void case2(Scanner sc, CumpleRepository repo) {
        System.out.print("Día: ");
        int DIA = Integer.parseInt(sc.nextLine());
        List<CumpleAgenda> porDia = repo.buscarPorDia(DIA);

        if (porDia.isEmpty()) {
            System.out.println("Sin resultados.");
        } else {
            for (CumpleAgenda c : porDia) {
                System.out.println(c.getNombre() + ": " + c.getDia() + "/" + c.getMes());
            }
        }
    }

    private static void caso1(CumpleRepository repo) {
        List<CumpleAgenda> lista = repo.getLista();
        if (lista.isEmpty()) {
            System.out.println("Vacío.");
        } else {
            for (CumpleAgenda c : lista) {
                System.out.println(c.getNombre() + ": " + c.getDia() + "/" + c.getMes());
            }
        }
    }

    private static void impresionMenu() {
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
