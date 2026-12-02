package edu.masanz.da.ut4.vista.consola;

import edu.masanz.da.ut4.conf.Const;

import java.util.Scanner;

import static edu.masanz.da.ut4.conf.Const.JUGADOR;

public class GUI {

    public static final Scanner scanner = new Scanner(System.in);

    public static void mostrarTitulo() {

        System.out.print("PROYECTO UT4");
    }

    public static void mostrarMenu() {

        System.out.println("Opciones disponibles: ");
        System.out.println("W. Mover arriba");
        System.out.println("A. Mover izquierda");
        System.out.println("S. Mover abajo");
        System.out.println("D. Mover derecha");
        System.out.println("0. salir");
    }

    public static void mostrarCasilla(String simbolo) {

        if (simbolo.equals(Const.JUGADOR)){
            System.out.print("["+Const.JUGADOR+"]");
        } else if (simbolo.equals(Const.COLOCADA)) {
            System.out.print("["+Const.COLOCADA+"]");
        } else if (simbolo.equals(Const.DESTINO)) {
            System.out.print("["+Const.DESTINO+"]");
        } else if (simbolo.equals(Const.LIBRE)) {
            System.out.print("["+Const.LIBRE+"]");
        } else if (simbolo.equals(Const.PIEDRA)) {
            System.out.print("["+Const.PIEDRA+"]");
        } else if (simbolo.equals(Const.SUPERPUESTO)) {
            System.out.print("["+Const.SUPERPUESTO+"]");

        }
    }

    public static void nuevaLinea() {
        System.out.println();
    }

    public static void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }

    public static String pedirAccion() {

        System.out.println("Introduce una acción:");

        String accion = scanner.nextLine();

        if (accion.isBlank()){
            return "0";
        }

        return accion.toUpperCase();
    }
}
