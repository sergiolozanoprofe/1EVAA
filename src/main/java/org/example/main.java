package org.example;

import org.example.main.Constante.java;

import java.util.List;
import java.util.Scanner;

public class main {

    public static final String STRING1 = "4";
    public static final String STRING = STRING1;

    public static void main(String[] args) {

        cumple_repository REPO = new cumple_repository();
        Scanner SC = new Scanner(System.in);
        boolean SALIR = false;

        while (!SALIR) {

            System.out.println(java.AGENDA);
            System.out.println(java.X);
            System.out.println(java.BUSCAR_POR_DIA);
            System.out.println(java.BUSCAR_POR_NOMBRE);
            System.out.println(java.AÑADIR);
            System.out.println(java.ELIMINAR);
            System.out.println(java.SALIR);
            System.out.print(java.OPCIÓN);

            String opcion = SC.nextLine();

            switch (opcion) {

                case java.STRING:
                    List<cumple_agenda> lista = REPO.GetLista();
                    if (lista.isEmpty()) {
                        System.out.println(java.VACÍO);
                    } else {
                        for (cumple_agenda c : lista) {
                            System.out.println(c.GetNombre() + java.STRING + c.GetDia() + java.STRING + c.GetMes());
                        }
                    }
                    break;

                case java.STRING:
                    System.out.print(java.DÍA);
                    int DIA = Integer.parseInt(SC.nextLine());
                    List<cumple_agenda> porDia = REPO.BuscarPorDia(DIA);

                    if (porDia.isEmpty()) {
                        System.out.println(java.SIN_RESULTADOS);
                    } else {
                        for (cumple_agenda c : porDia) {
                            System.out.println(c.GetNombre() + java.STRING + c.GetDia() + java.STRING + c.GetMes());
                        }
                    }
                    break;

                case "3":
                    System.out.print("Nombre: ");
                    String NOMBRE_BUSCAR = SC.nextLine();
                    cumple_agenda encontrado = REPO.BuscarPorNombre(NOMBRE_BUSCAR);

                    if (encontrado == null) {
                        System.out.println("No encontrado.");
                    } else {
                        System.out.println(encontrado.GetNombre() + ": " +
                                encontrado.GetDia() + "/" + encontrado.GetMes());
                    }
                    break;

                case STRING:
                    System.out.print(java.NOMBRE);
                    String NOMBRE = SC.nextLine();
                    System.out.print(java.DÍA);
                    int D = Integer.parseInt(SC.nextLine());
                    System.out.print(java.MES);
                    int M = Integer.parseInt(SC.nextLine());

                    REPO.AddCumple(new cumple_agenda(NOMBRE, D, M));
                    break;

                case java.STRING1:
                    System.out.print(java.NOMBRE_A_ELIMINAR);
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
