package org.example;

import java.util.List;
import java.util.Scanner;

public class main {

    public static void main(String[] args) {

        Cumple_Repository repo = new Cumple_Repository();
        Scanner sc = new Scanner(System.in);
        boolean salir = false;

        while (!salir) {

            System.out.println("\n=== AGENDA ===");
            System.out.println("1. Listar");
            System.out.println("2. Buscar por día");
            System.out.println("3. Buscar por nombre");
            System.out.println("4. Añadir");
            System.out.println("5. Eliminar");
            System.out.println("6. Salir");
            System.out.print("Opción: ");

            String opcion = sc.nextLine();

            switch (opcion) {

                case "1":
                    List<Cumple_Agenda> lista = repo.GetLista();
                    if (lista.isEmpty()) {
                        System.out.println("Vacío.");
                    } else {
                        for (Cumple_Agenda c : lista) {
                            System.out.println(c.GetNombre() + ": " + c.GetDia() + "/" + c.GetMes());
                        }
                    }
                    break;

                case "2":
                    System.out.print("Día: ");
                    int DIA = Integer.parseInt(sc.nextLine());
                    List<Cumple_Agenda> porDia = repo.BuscarPorDia(DIA);

                    if (porDia.isEmpty()) {
                        System.out.println("Sin resultados.");
                    } else {
                        for (Cumple_Agenda c : porDia) {
                            System.out.println(c.GetNombre() + ": " + c.GetDia() + "/" + c.GetMes());
                        }
                    }
                    break;

                case "3":
                    System.out.print("Nombre: ");
                    String NOMBRE_BUSCAR = sc.nextLine();
                    Cumple_Agenda encontrado = repo.BuscarPorNombre(NOMBRE_BUSCAR);

                    if (encontrado == null) {
                        System.out.println("No encontrado.");
                    } else {
                        System.out.println(encontrado.GetNombre() + ": " +
                                encontrado.GetDia() + "/" + encontrado.GetMes());
                    }
                    break;

                case "4":
                    System.out.print("Nombre: ");
                    String NOMBRE = sc.nextLine();
                    System.out.print("Día: ");
                    int D = Integer.parseInt(sc.nextLine());
                    System.out.print("Mes: ");
                    int M = Integer.parseInt(sc.nextLine());

                    repo.AddCumple(new Cumple_Agenda(NOMBRE, D, M));
                    break;

                case "5":
                    System.out.print("Nombre a eliminar: ");
                    String NOMBRE_ELIM = sc.nextLine();
                    repo.EliminarPorNombre(NOMBRE_ELIM);
                    break;

                case "6":
                    salir = true;
                    break;
            }
        }
    }
}
