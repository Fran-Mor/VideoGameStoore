package cl.duoc.videogamestoore.util;

import java.util.Locale;


public final class Formato {

    private static final Locale CHILE = Locale.forLanguageTag("es-CL");

    private Formato() {
    }


    public static String pesos(int valor) {
        return String.format(CHILE, "$%,d", valor);
    }
}
