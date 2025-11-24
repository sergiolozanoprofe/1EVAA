package org.example;

import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        CumpleRepository repo = new CumpleRepository();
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
                    List<CumpleAgenda> lista = repo.getLista();
                    if (lista.isEmpty()) {
                        System.out.println("Vacío.");
                    } else {
                        for (CumpleAgenda c : lista) {
                            System.out.println(c.getNombre() + ": " + c.getDia() + "/" + c.getMes());
                        }
                    }
                    break;

                case "2":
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
                    break;

                case "3":
                    System.out.print("Nombre: ");
                    String nombreBuscar = sc.nextLine();
                    CumpleAgenda encontrado = repo.buscarPorNombre(nombreBuscar);

                    if (encontrado == null) {
                        System.out.println("No encontrado.");
                    } else {
                        System.out.println(encontrado.getNombre() + ": " +
                                encontrado.getDia() + "/" + encontrado.getMes());
                    }
                    break;

                case "4":
                    System.out.print("Nombre: ");
                    String nombre = sc.nextLine();
                    System.out.print("Día: ");
                    int d = Integer.parseInt(sc.nextLine());
                    System.out.print("Mes: ");
                    int m = Integer.parseInt(sc.nextLine());

                    repo.addCumple(new CumpleAgenda(nombre, d, m));
                    break;

                case "5":
                    System.out.print("Nombre a eliminar: ");
                    String nombreElim = sc.nextLine();
                    repo.eliminarPorNombre(nombreElim);
                    break;

                case "6":
                    salir = true;
                    break;
            }
        }
    }
}
