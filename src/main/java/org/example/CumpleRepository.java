package org.example;

import java.util.ArrayList;
import java.util.List;

/** Este es el acceso a la información. Según lo que haya introducido el usuario en clase Main y leído por la clase CumpleAgenda,
 * se ejecutan distintas acciones
@author Miguel Rincones
 */

public class CumpleRepository {

    /**
     * Aquí se genera una lista a través de un Array y se la da al usuario
     */
    private List<CumpleAgenda> lista = new ArrayList<>();

    public List<CumpleAgenda> getLista() {
        return lista;
    }

    /**
     * Esta es la opción cuando queremos añadir un cumpleaños nuevo
     */

    public void addCumple(CumpleAgenda cumple) {
        lista.add(cumple);
    }

    /**
     *Búsqueda por nombre
     */

    public CumpleAgenda buscarPorNombre(String nombre) {
        for (CumpleAgenda c : lista) {
            if (c.getNombre().equalsIgnoreCase(nombre)) {
                return c;
            }
        }
        return null;
    }

    /**
     * Búsqueda por día
     */

    public List<CumpleAgenda> buscarPorDia(int dia) {
        List<CumpleAgenda> resultado = new ArrayList<>();
        for (CumpleAgenda c : lista) {
            if (c.getDia() == dia) {
                resultado.add(c);
            }
        }
        return resultado;
    }

    /**
     * Borrar un cumple por nombre en caso de que no lo encuentre
     */

    public boolean eliminarPorNombre(String nombre) {
        CumpleAgenda encontrado = buscarPorNombre(nombre);
        if (encontrado != null) {
            lista.remove(encontrado);
            return true;
        }
        return false;
    }
}
