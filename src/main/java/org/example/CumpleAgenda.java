package org.example;

/**En esta clase es donde se lee la información que el usuario ha introducido y según eso,
 * envía comandos a la clase Repository para acceder a la información y devolvérsela al usuario.
 * Es una clase intermedia.
 * @author Miguel Rincones
 */

public class CumpleAgenda {

    private String nombre;
    private int dia;
    private int mes;

    public CumpleAgenda(String nombre, int dia, int mes) {
        this.nombre = nombre;
        this.dia = dia;
        this.mes = mes;
    }

    /**
     * Interpreta el nombre
     */

    public String getNombre() {
        return nombre;
    }

    /**
     * Interpreta el día
     */


    public int getDia() {
        return dia;
    }

    /**
     * Interpreta el mes
     */

    public int getMes() {
        return mes;
    }
}
