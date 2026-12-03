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

    public static boolean validacionNie(String nie) {
        if (nie == null || nie.length() != 9) {
            return false;
        }

        nie = nie.toUpperCase();

        String numeroNie;

        if (nie.charAt(0) == 'X') {
            numeroNie = "0" + nie.substring(1, 8);
        } else if (nie.charAt(0) == 'Y') {
            numeroNie = "1" + nie.substring(1, 8);
        } else if (nie.charAt(0) == 'Z') {
            numeroNie = "2" + nie.substring(1, 8);
        } else {
            return false;
        }

        String letraNie = nie.substring(8);
        String letras = "TRWAGMYFPDXBNJZSQVHLCKE";

        int numero;
        try {
            numero = Integer.parseInt(numeroNie);
        } catch (NumberFormatException e) {
            return false;
        }

        char letraCorrecta = letras.charAt(numero % 23);

        return letraNie.equals(String.valueOf(letraCorrecta));
    }
}
