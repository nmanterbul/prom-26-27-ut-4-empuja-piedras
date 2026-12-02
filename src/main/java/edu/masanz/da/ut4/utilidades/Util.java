package edu.masanz.da.ut4.utilidades;

import edu.masanz.da.ut4.conf.Const;
import edu.masanz.da.ut4.modelo.Nivel;

public class Util {

    public static Nivel generarNivel(int n) {


        if (n == 1){

            for (int i = 0; i < Const.NIVELES.length(); i++) {

                if ((Const.NIVELES.charAt(i) + "").equals(".") && !(Const.NIVELES.charAt(i) + "").equals("D") && !(Const.NIVELES.charAt(i) + "").equals("T")){
                    String nivel = Const.NIVELES.substring(i);
                    Nivel nivel1 = new Nivel("Primer empuje", nivel, 1);

                    return nivel1;
                }
            }





        } else if (n == 2) {

            String nivel = Const.NIVELES.substring(53,118);
            Nivel nivel2 = new Nivel("Dos entregas", nivel, 2);

            return nivel2;

        } else if (n == 3) {

            String nivel = Const.NIVELES.substring(118,193);
            Nivel nivel3 = new Nivel("Tres caminos", "", 3);

            return nivel3;
        }

        return null;
    }

    public static int getTotalNiveles() {

        String niveles = Const.NIVELES;
        int num = 0;

        for (int i = 0; i < niveles.length(); i++) {
            if (niveles.charAt(i) == ' ') {
                num++;
            }
        }



        return num;
    }
}
