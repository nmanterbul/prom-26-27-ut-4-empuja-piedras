package edu.masanz.da.ut4.modelo;

import edu.masanz.da.ut4.conf.Const;
import edu.masanz.da.ut4.utilidades.Util;
import edu.masanz.da.ut4.vista.consola.GUI;

public class Nivel {

   private String titulo;
   private String nivelInicial;
   private String nivelActual;
   private int nunNivel;
   private Personaje personaje;

    public Nivel(String titulo, String nivel, int numNivel) {
        this.titulo = titulo;
        this.nivelInicial = nivel;
        this.nivelActual = nivel;
        this.nunNivel = numNivel;

     //   if (this.personaje == null){
      //      throw new RuntimeException("El jugador no existe.");
       // }

    }

    public Personaje buscarPersonaje() {

        for (int i = 0; i < nivelActual.length(); i++) {
            if ((nivelActual.charAt(i) + "").equals(Const.JUGADOR)){

                return personaje;
            }


        }

        return null;
    }

    public String obtenerCasilla(int fila, int columna) {
        if (!contiene(fila,columna)){
            return null;
        }

        int posicion = fila * getColumnas()  + columna;


        return nivelActual.substring(posicion,posicion+1);
    }

    public void modificarCasilla(int fila, int columna, String casilla) {

        if (contiene(fila,columna)){

            int posicion = fila * getColumnas()  + columna;
            String inicio = "";
            nivelActual = nivelActual.substring(0, posicion)+ casilla + nivelActual.substring(posicion+1) ;
        }
    }

    public boolean contiene(int fila, int columna) {


        if(fila<=6 && fila >=0 && columna <=7 && columna >=0){
            return true;


        }
        return false;
    }

    public int getFilas() {

        int filas = 0;

        for (int i = 0; i < nivelActual.length(); i++) {
            for (int j = 0; j < nivelActual.length(); j++) {

            }
            filas++;
        }
        return filas;
    }

    public int getColumnas() {


        return 0;
    }

    public boolean estaTerminada() {

        int filas = 6;
        int columnas = 7;
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
               String casilla =  obtenerCasilla(i,j);

               if (casilla.equals(Const.JUGADOR)){
                   return false;
               }
            }
        }


        return true;
    }

    public boolean mover(String accion) {


        if (accion == null || estaTerminada()){
            return false;
        }

        int fila = personaje.getFila();
        int columna = personaje.getColumna();
        switch (accion){

            case "W":
           fila--;
            break;

            case "A":
                columna--;
                break;

            case "S":
                fila++;
                break;

            case "D":
                columna++;
                break;

            default:
                return false;

        }

        if (!contiene(fila, columna)){
            return false;
        }

        personaje.setFila(fila);
        personaje.setColumna(columna);
        return true;
    }

    public void mostrarMapa() {

        for (int fila = 0; fila < 6; fila++) {
            for (int col = 0; col < 7; col++) {

                String casilla = obtenerCasilla(fila,col);

                if (fila == 2 && col == 1){

                    GUI.mostrarCasilla(Const.JUGADOR);
                }

                GUI.mostrarCasilla(casilla);

            }
            GUI.nuevaLinea();
        }
    }

    public void gestionarAccion(String accion) {

        switch (accion){


            case "A", "W", "S", "D":
                mover(accion);
                GUI.mostrarMensaje("Fila: "+personaje.getFila()+ "Columna"+personaje.getColumna());

                break;

            default:
                GUI.mostrarMensaje("Accion desconocida.");
        }



    }

    public String getTitulo() {
        return titulo;
    }

    public void reiniciar() {




    }

    public void siguienteNivel() {

        if (nivelActual.equals(Const.NIVELES.substring(6,52))){
            Util.generarNivel(1);
        }else if (nivelActual.equals(Const.NIVELES.substring(53,118))){
            Util.generarNivel(2);
        }else if (nivelActual.equals(Const.NIVELES.substring(118,193))){
            Util.generarNivel(3);
        }
    }

    public int getNumNivel() {
        return nunNivel;
    }

    public String getNivelInicial() {
        return nivelInicial;
    }
}
