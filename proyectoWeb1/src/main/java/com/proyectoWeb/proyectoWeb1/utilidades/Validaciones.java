package com.proyectoWeb.proyectoWeb1.utilidades;

public class Validaciones {
    public static boolean validacionDni(String dni){

        if(dni == null || dni.length() !=9){
            return false;
        }

        String numeroDni = dni.substring(0,8);
        String letraDni = dni.substring(8).toUpperCase();

        String letras = "TRWAGMYFPDXBNJZSQVHLCKE";
        int numero;

        try {
            numero = Integer.parseInt(numeroDni);
        }   catch (NumberFormatException e){
            return false;
        }

        char letraCorrecta = letras.charAt(numero % 23);

        return letraDni.equals(String.valueOf(letraCorrecta));


    }
}
