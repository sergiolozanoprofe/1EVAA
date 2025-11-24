package org.example;

import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        CumpleRepository repo = new CumpleRepository();
        Scanner sc = new Scanner(System.in);
        boolean salir = false;

        while (!salir) {

            System.out.println(Constantes.MENU_TITULO);
            System.out.println(Constantes.MENU_LISTAR);
            System.out.println(Constantes.MENU_BUSCAR);
            System.out.println(Constantes.MENU_BUSCAR_NOMBRE);
            System.out.println(Constantes.MENU_ANHADIR);
            System.out.println(Constantes.MENU_ELIMINAR);
            System.out.println(Constantes.MENU_SALIR);
            System.out.print(Constantes.MENU_OPCION);

            String opcion = sc.nextLine();

            switch (opcion) {

                case "1":
                    List<cumpleAgenda> lista = repo.getLista();
                    if (lista.isEmpty()) {
                        System.out.println(Constantes.VACIO);
                    } else {
                        for (cumpleAgenda c : lista) {
                            System.out.println(c.getNombre() + ": " + c.getDia() + "/" + c.getMes());
                        }
                    }
                    break;

                case "2":
                    System.out.print(Constantes.DIA);
                    int DIA = Integer.parseInt(sc.nextLine());
                    List<cumpleAgenda> porDia = repo.buscarPorDia(DIA);

                    if (porDia.isEmpty()) {
                        System.out.println(Constantes.SIN_RESULTADOS);
                    } else {
                        for (cumpleAgenda c : porDia) {
                            System.out.println(c.getNombre() + ": " + c.getDia() + "/" + c.getMes());
                        }
                    }
                    break;

                case "3":
                    System.out.print(Constantes.NOMBRE);
                    String NOMBRE_BUSCAR = sc.nextLine();
                    cumpleAgenda encontrado = repo.BuscarPorNombre(NOMBRE_BUSCAR);

                    if (encontrado == null) {
                        System.out.println(Constantes.NO_ENCONTRADO);
                    } else {
                        System.out.println(encontrado.getNombre() + ": " +
                                encontrado.getDia() + "/" + encontrado.getMes());
                    }
                    break;

                case "4":
                    System.out.print(Constantes.NOMBRE);
                    String NOMBRE = sc.nextLine();
                    System.out.print(Constantes.DIA);
                    int D = Integer.parseInt(sc.nextLine());
                    System.out.print(Constantes.MES);
                    int M = Integer.parseInt(sc.nextLine());

                    repo.addcumple(new cumpleAgenda(NOMBRE, D, M));
                    break;

                case "5":
                    System.out.print(Constantes.NOMBRE_A_ELIMINAR);
                    String NOMBRE_ELIM = sc.nextLine();
                    repo.eliminarPorNombre(NOMBRE_ELIM);

                case "6":
                    salir = true;
                    break;
            }
        }
    }
}
