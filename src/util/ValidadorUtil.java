package util;

import java.util.regex.Pattern;

public class ValidadorUtil {
    // Regex compiladas uma única vez (mais eficiente que recompilar a cada chamada)
    private static final Pattern DATA_PATTERN = Pattern.compile("^\\d{2}/\\d{2}/\\d{4}$");
    private static final Pattern VALOR_PATTERN = Pattern.compile("^\\d+([.,]\\d{1,2})?$");

    public static boolean isDataValida(String data) {
        if (data == null || data.isBlank()) {
            return false;
        }
        return DATA_PATTERN.matcher(data).matches();
    }

    public static boolean isValorValido(String valor) {
        if (valor == null || valor.isBlank()) {
            return false;
        }
        return VALOR_PATTERN.matcher(valor).matches();
    }

    public static boolean isTextoValido(String texto) {
        return texto != null && !texto.isBlank() && texto.trim().length() >= 2;
    }
}
