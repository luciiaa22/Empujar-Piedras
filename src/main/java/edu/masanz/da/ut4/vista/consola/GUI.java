package edu.masanz.da.ut4.vista.consola;

import javafx.scene.paint.Color;

import java.util.Scanner;

public class GUI {

    public static void mostrarTitulo() {
        System.out.println("PROYECTO UT4");
    }


    public static void mostrarMenu() {
        System.out.println("Opciones disponibles: ");
        System.out.println("W. Mover arriba");
        System.out.println("A. Mover izquierda");
        System.out.println("S. Mover abajo");
        System.out.println("D. Mover derecha");
        System.out.println("0. Salir");
        System.out.println();
    }


    public static void mostrarCasilla(String simbolo) {
        switch (simbolo.toUpperCase()) {
            case "J":
                Color.web("#076e9b");
                break;
            case "P":
                Color.web("#56636e");
                break;
            case "D":
                Color.web("#cf4164");
                break;
            case "*":
                Color.web("#238569");
                break;
        }
        System.out.println("[" + simbolo + "]");
    }


    public static void nuevaLinea() {
        System.out.println();
    }


    public static void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }


    public static String pedirAccion() {
        System.out.println("Introduce una acción: ");
        if (pedirAccion().isEmpty()) {
            return "0";
        }
        return pedirAccion().toUpperCase();
    }
}
