package org.example;


//Autor:Ion Madan
//Clase que contiene las variables y sus declaraciones para así poder utilizarlas
public class Cumple_Agenda {

    private String nombre;
    private int dia;
    private int mes;


    //Métudo que guarda el nombre, dia y mes introducidos
    public Cumple_Agenda(String nombre, int dia, int mes) {
        this.nombre = nombre;
        this.dia = dia;
        this.mes = mes;
    }

    public String GetNombre() {
        return nombre;
    }

    public int GetDia() {
        return dia;
    }

    public int GetMes() {
        return mes;
    }
}
