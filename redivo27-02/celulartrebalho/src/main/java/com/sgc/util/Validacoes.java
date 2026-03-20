package com.sgc.util;

public class Validacoes {

    public static int validarBateria(int bateria) {
        if (bateria < 0) return 0;
        if (bateria > 100) return 100;
        return bateria;
    }

    public static boolean campoPreenchido(String texto) {
        return texto != null && !texto.trim().isEmpty();
    }
}
