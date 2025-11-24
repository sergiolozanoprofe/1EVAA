package org.example;

import java.util.ArrayList;
import java.util.List;

public class CumpleRepository {

    private List<CumpleAgenda> LISTA = new ArrayList<>();

    public List<CumpleAgenda> GetLista() {
        return LISTA;
    }

    public void AddCumple(CumpleAgenda cumple) {
        LISTA.add(cumple);
    }

    public CumpleAgenda BuscarPorNombre(String nombre) {
        for (CumpleAgenda c : LISTA) {
            if (c.getNombre().equalsIgnoreCase(nombre)) {
                return c;
            }
        }
        return null;
    }

    public List<CumpleAgenda> BuscarPorDia(int dia) {
        List<CumpleAgenda> resultado = new ArrayList<>();
        for (CumpleAgenda c : LISTA) {
            if (c.getDia() == dia) {
                resultado.add(c);
            }
        }
        return resultado;
    }

    public boolean EliminarPorNombre(String nombre) {
        CumpleAgenda encontrado = BuscarPorNombre(nombre);
        if (encontrado != null) {
            LISTA.remove(encontrado);
            return true;
        }
        return false;
    }
}
