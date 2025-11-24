package org.example;

import java.util.ArrayList;
import java.util.List;

//Autor:Ion Madan
//Clase que contiene las declaraciones y los métodos necesarios
public class Cumple_Repository {

    private List<Cumple_Agenda> lista = new ArrayList<>();

    public List<Cumple_Agenda> GetLista() {
        return lista;
    }

    public void AddCumple(Cumple_Agenda cumple) {
        lista.add(cumple);
    }


    //Métudo que guarda la lista de nombres
    public Cumple_Agenda BuscarPorNombre(String nombre) {
        for (Cumple_Agenda c : lista) {
            if (c.GetNombre().equalsIgnoreCase(nombre)) {
                return c;
            }
        }
        return null;
    }

    //Métudo que hace la lista de dias y da un resultado
    public List<Cumple_Agenda> BuscarPorDia(int dia) {
        List<Cumple_Agenda> resultado = new ArrayList<>();
        for (Cumple_Agenda c : lista) {
            if (c.GetDia() == dia) {
                resultado.add(c);
            }
        }
        return resultado;
    }

    //Métudo que busca los nombres y devuelve el necesario
    public boolean EliminarPorNombre(String nombre) {
        Cumple_Agenda encontrado = BuscarPorNombre(nombre);
        if (encontrado != null) {
            lista.remove(encontrado);
            return true;
        }
        return false;
    }
}
