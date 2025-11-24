package org.example;

public class Cumple_Agenda {

    private String nombre;
    private int dia;
    private int mes;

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
