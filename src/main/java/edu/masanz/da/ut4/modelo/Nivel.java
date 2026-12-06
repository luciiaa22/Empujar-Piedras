package edu.masanz.da.ut4.modelo;

import edu.masanz.da.ut4.conf.Const;
import edu.masanz.da.ut4.utilidades.Util;
import edu.masanz.da.ut4.vista.consola.GUI;

public class Nivel {

    private String titulo;
    private int numNivel;
    private String nivel;
    private Personaje personaje;

    public Nivel(String titulo, String nivel, int numNivel) {
        this.titulo = titulo;
        this.nivel = nivel;
        this.numNivel = numNivel;
    }


    public Personaje buscarPersonaje() {
        for (int i = 0; i < getFilas(); i++) {
            for (int j = 0; j < getColumnas(); j++) {
                if (Const.JUGADOR.equals(obtenerCasilla(i,j))) {
                    return new Personaje(i,j);
                }
            }
        }
    return null;
    }


    public String obtenerCasilla(int fila, int columna) {


        return null;
    }

    public void modificarCasilla(int fila, int columna, String casilla) {
    }

    public boolean contiene(int fila, int columna) {
        return false;
    }

    public int getFilas() {
        return 0;
    }

    public int getColumnas() {
        return 0;
    }

    public boolean estaTerminada() {
        return false;
    }

    public boolean mover(String accion) {
        return false;
    }

    public void mostrarMapa() {
    }

    public void gestionarAccion(String accion) {
    }

    public String getTitulo() {
        return null;
    }

    public void reiniciar() {
    }

    public void siguienteNivel() {
    }

    public int getNumNivel() {
        return 0;
    }

    public String getNivelInicial() {
        return null;
    }
}
