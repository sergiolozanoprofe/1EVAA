package org.example;

import java.util.List;
import java.util.Scanner;

public class main {

    public static void main(String[] args) {

        cumple_repository REPO = new cumple_repository();
        Scanner SC = new Scanner(System.in);
        boolean SALIR = false;

        while (!SALIR) {

            extracted();

            String opcion = SC.nextLine();

            switch (opcion) {

                case "1":
                    extracted(REPO);
                    break;

                case "2":
                    extracted(SC, REPO);
                    break;

                case "3":
                    extracted1(SC, REPO);
                    break;

                case "4":
                    extracted2(SC, REPO);
                    break;

                case "5":
                    extracted3(SC, REPO);
                    break;

                case "6":
                    SALIR = isSalir();
                    break;
            }
        }
    }

    private static boolean isSalir() {
        boolean SALIR;
        SALIR = true;
        return SALIR;
    }

    private static void extracted3(Scanner SC, cumple_repository REPO) {
        System.out.print("Nombre a eliminar: ");
        String NOMBRE_ELIM = SC.nextLine();
        REPO.EliminarPorNombre(NOMBRE_ELIM);
    }

    private static void extracted2(Scanner SC, cumple_repository REPO) {
        System.out.print("Nombre: ");
        String NOMBRE = SC.nextLine();
        System.out.print("Día: ");
        int D = Integer.parseInt(SC.nextLine());
        System.out.print("Mes: ");
        int M = Integer.parseInt(SC.nextLine());

        REPO.AddCumple(new cumple_agenda(NOMBRE, D, M));
    }

    private static void extracted1(Scanner SC, cumple_repository REPO) {
        System.out.print("Nombre: ");
        String NOMBRE_BUSCAR = SC.nextLine();
        cumple_agenda encontrado = REPO.BuscarPorNombre(NOMBRE_BUSCAR);

        if (encontrado == null) {
            System.out.println("No encontrado.");
        } else {
            System.out.println(encontrado.GetNombre() + ": " +
                    encontrado.GetDia() + "/" + encontrado.GetMes());
        }
    }

    private static void extracted(Scanner SC, cumple_repository REPO) {
        System.out.print("Día: ");
        int DIA = Integer.parseInt(SC.nextLine());
        List<cumple_agenda> porDia = REPO.BuscarPorDia(DIA);

        if (porDia.isEmpty()) {
            System.out.println("Sin resultados.");
        } else {
            for (cumple_agenda c : porDia) {
                System.out.println(c.GetNombre() + ": " + c.GetDia() + "/" + c.GetMes());
            }
        }
    }

    private static void extracted(cumple_repository REPO) {
        List<cumple_agenda> lista = REPO.GetLista();
        if (lista.isEmpty()) {
            System.out.println("Vacío.");
        } else {
            for (cumple_agenda c : lista) {
                System.out.println(c.GetNombre() + ": " + c.GetDia() + "/" + c.GetMes());
            }
        }
    }

    private static void extracted() {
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
