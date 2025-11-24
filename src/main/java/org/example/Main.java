package org.example;

import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        CumpleRepository repo = new CumpleRepository();
        Scanner sc = new Scanner(System.in);
        boolean salir = false;

        while (!salir) {

            System.out.println(Constantes.AGENDA);
            System.out.println(Constantes.LISTAR);
            System.out.println(Constantes.BUSCAR_POR_DIA);
            System.out.println(Constantes.BUSCAR_POR_NOMBRE);
            System.out.println(Constantes.ANADIR);
            System.out.println(Constantes.ELIMINAR);
            System.out.println(Constantes.SALIR);
            System.out.print(Constantes.OPCION);

            String opcion = sc.nextLine();

            switch (opcion) {

                case "1":
                    List<CumpleAgenda> lista = repo.getLista();
                    if (lista.isEmpty()) {
                        System.out.println(Constantes.VACIO);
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
                    System.out.print(Constantes.DIA);
                    int DIA = Integer.parseInt(SC.nextLine());
                    List<cumple_agenda> porDia = REPO.BuscarPorDia(DIA);

                    if (porDia.isEmpty()) {
                        System.out.println(Constantes.SIN_RESULTADOS);
                    } else {
                        for (CumpleAgenda c : porDia) {
                            System.out.println(c.getNombre() + ": " + c.getDia() + "/" + c.getMes());
                        }
                    }
                    break;

                case "3":
                    System.out.print(Constantes.NOMBRE);
                    String nombreBuscar = sc.nextLine();
                    CumpleAgenda encontrado = repo.buscarPorNombre(nombreBuscar);

                    if (encontrado == null) {
                        System.out.println(Constantes.NO_ENCONTRADO);
                    } else {
                        System.out.println(encontrado.getNombre() + ": " +
                                encontrado.getDia() + "/" + encontrado.getMes());
                    }
                    break;

                case "4":
                    System.out.print(Constantes.NOMBRE);
                    String nombre = sc.nextLine();
                    System.out.print(Constantes.DIA);
                    int d = Integer.parseInt(sc.nextLine());
                    System.out.print(Constantes.MES);
                    int m = Integer.parseInt(sc.nextLine());

                    repo.addCumple(new CumpleAgenda(nombre, d, m));
                    break;

                case "5":
                    System.out.print("Nombre a eliminar: ");
                    String nombreElim = sc.nextLine();
                    repo.eliminarPorNombre(nombreElim);
                    System.out.print(Constantes.NOMBRE_A_ELIMINAR);
                    String NOMBRE_ELIM = SC.nextLine();
                    REPO.EliminarPorNombre(NOMBRE_ELIM);
                    break;

                case "6":
                    salir = true;
                    break;
            }
        }
    }
}
