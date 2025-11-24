package org.example;

import java.util.List;
import java.util.Scanner;

public class main {

    public static void main(String[] args) {

        cumple_repository REPO = new cumple_repository();
        Scanner SC = new Scanner(System.in);
        boolean SALIR = false;

        while (!SALIR) {

            System.out.println(Constantes.MENU_TITULO);
            System.out.println(Constantes.MENU_LISTAR);
            System.out.println(Constantes.MENU_BUSCAR);
            System.out.println(Constantes.MENU_BUSCAR_NOMBRE);
            System.out.println(Constantes.MENU_ANHADIR);
            System.out.println(Constantes.MENU_ELIMINAR);
            System.out.println(Constantes.MENU_SALIR);
            System.out.print(Constantes.MENU_OPCION);

            String opcion = SC.nextLine();

            switch (opcion) {

                case "1":
                    List<cumple_agenda> lista = REPO.GetLista();
                    if (lista.isEmpty()) {
                        System.out.println(Constantes.VACIO);
                    } else {
                        for (cumple_agenda c : lista) {
                            System.out.println(c.GetNombre() + ": " + c.GetDia() + "/" + c.GetMes());
                        }
                    }
                    break;

                case "2":
                    System.out.print(Constantes.DIA);
                    int DIA = Integer.parseInt(SC.nextLine());
                    List<cumple_agenda> porDia = REPO.BuscarPorDia(DIA);

                    if (porDia.isEmpty()) {
                        System.out.println(Constantes.SIN_RESULTADOS);
                    } else {
                        for (cumple_agenda c : porDia) {
                            System.out.println(c.GetNombre() + ": " + c.GetDia() + "/" + c.GetMes());
                        }
                    }
                    break;

                case "3":
                    System.out.print(Constantes.NOMBRE);
                    String NOMBRE_BUSCAR = SC.nextLine();
                    cumple_agenda encontrado = REPO.BuscarPorNombre(NOMBRE_BUSCAR);

                    if (encontrado == null) {
                        System.out.println(Constantes.NO_ENCONTRADO);
                    } else {
                        System.out.println(encontrado.GetNombre() + ": " +
                                encontrado.GetDia() + "/" + encontrado.GetMes());
                    }
                    break;

                case "4":
                    System.out.print(Constantes.NOMBRE);
                    String NOMBRE = SC.nextLine();
                    System.out.print(Constantes.DIA);
                    int D = Integer.parseInt(SC.nextLine());
                    System.out.print(Constantes.MES);
                    int M = Integer.parseInt(SC.nextLine());

                    REPO.AddCumple(new cumple_agenda(NOMBRE, D, M));
                    break;

                case "5":
                    System.out.print(Constantes.NOMBRE_A_ELIMINAR);
                    String NOMBRE_ELIM = SC.nextLine();
                    REPO.EliminarPorNombre(NOMBRE_ELIM);
                    break;

                case "6":
                    SALIR = true;
                    break;
            }
        }
    }
}
