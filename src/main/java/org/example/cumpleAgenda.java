package org.example;

public class cumpleAgenda{

    private String NAME;
    private int DIA;
    private int MES;

    public cumple_agenda(String nombre, int dia, int mes) {
        this.NAME = nombre;
        this.DIA = dia;
        this.MES = mes;
    }

    public String GetNmae() {
        return NAME;
    }

    public int GetDia() {
        return DIA;
    }

    public int GetMes() {
        return MES;
    }
}
