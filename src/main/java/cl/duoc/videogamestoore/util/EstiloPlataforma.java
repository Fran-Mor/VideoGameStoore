package cl.duoc.videogamestoore.util;

import cl.duoc.videogamestoore.model.Plataforma;
import javafx.scene.paint.Color;

import java.text.Normalizer;
import java.util.Locale;

/**
 * Relaciona cada plataforma con su color y sus variantes para la interfaz.
 */
public final class EstiloPlataforma {

    private static final Color pc = Color.web("#F6E3A7");
    private static final Color ps5 = Color.web("#A8CFEA");
    private static final Color xbox = Color.web("#9FDBA0");
    private static final Color n_switch = Color.web("#F6A7A2");

    private EstiloPlataforma() {
    }

    public static Color colorDe(Plataforma plataforma) {
        if (plataforma == null || plataforma.getNombre() == null) {
            return null;
        }

        String nombre = normalizar(plataforma.getNombre());

        if (nombre.contains("xbox")) {
            return xbox;
        }
        if (nombre.contains("switch")) {
            return n_switch;
        }
        if (nombre.contains("ps5") || nombre.contains("playstation")) {
            return ps5;
        }
        if (nombre.equals("pc") || nombre.contains("comput")) {
            return pc;
        }
        return null;
    }

    private static String normalizar(String texto) {
        return Normalizer.normalize(texto.trim().toLowerCase(Locale.ROOT), Normalizer.Form.NFD)
                .replaceAll("\\p{M}", "")
                .replaceAll("\\s+", " ");
    }
}
