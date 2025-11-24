package org.example;

import java.util.List;
import java.util.Scanner;

public class main {

    public static void main(String[] args) {

        Cumple_Repository repo = new Cumple_Repository();
        Scanner sc = new Scanner(System.in);
        boolean salir = false;

        while (!salir) {

            System.out.println(Constantes.AGENDA);
            System.out.println(Constantes.LISTAR);
            System.out.println(Constantes.BUSCAR_POR_DÍA);
            System.out.println(Constantes.BUSCAR_POR_NOMBRE);
            System.out.println(Constantes.AÑADIR);
            System.out.println(Constantes.ELIMINAR);
            System.out.println(Constantes.SALIR);
            System.out.print(Constantes.OPCIÓN);

            String opcion = sc.nextLine();

            switch (opcion) {

                case "1":
                    List<Cumple_Agenda> lista = repo.GetLista();
                    if (lista.isEmpty()) {
                        System.out.println(Constantes.VACÍO);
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
                    System.out.print(Constantes.DÍA);
                    int DIA = Integer.parseInt(SC.nextLine());
                    List<cumple_agenda> porDia = REPO.BuscarPorDia(DIA);

                    if (porDia.isEmpty()) {
                        System.out.println(Constantes.SIN_RESULTADOS);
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
                    System.out.print(Constantes.NOMBRE_2);
                    String NOMBRE = SC.nextLine();
                    System.out.print(Constantes.DÍA_4);
                    int D = Integer.parseInt(SC.nextLine());
                    System.out.print(Constantes.MES);
                    int M = Integer.parseInt(SC.nextLine());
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
