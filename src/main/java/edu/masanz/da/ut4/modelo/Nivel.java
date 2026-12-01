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
        return nivelInicial;
    }
}
