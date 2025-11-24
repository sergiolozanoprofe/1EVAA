package org.example;

import java.util.ArrayList;
import java.util.List;

public class Cumple_Repository {

    private List<Cumple_Agenda> lista = new ArrayList<>();

    public List<Cumple_Agenda> GetLista() {
        return lista;
    }

    public void AddCumple(Cumple_Agenda cumple) {
        lista.add(cumple);
    }

    public Cumple_Agenda BuscarPorNombre(String nombre) {
        for (Cumple_Agenda c : lista) {
            if (c.GetNombre().equalsIgnoreCase(nombre)) {
                return c;
            }
        }
        return null;
    }

    public List<Cumple_Agenda> BuscarPorDia(int dia) {
        List<Cumple_Agenda> resultado = new ArrayList<>();
        for (Cumple_Agenda c : lista) {
            if (c.GetDia() == dia) {
                resultado.add(c);
            }
        }
        return resultado;
    }

    public boolean EliminarPorNombre(String nombre) {
        Cumple_Agenda encontrado = BuscarPorNombre(nombre);
        if (encontrado != null) {
            lista.remove(encontrado);
            return true;
        }
        return false;
    }
}
