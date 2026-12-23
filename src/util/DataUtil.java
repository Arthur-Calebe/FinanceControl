package util;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class DataUtil {
    public static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public static String formatar(LocalDate data) {
        if (data == null) {
            return "";
        }
        return data.format(FORMATTER);
    }

    public static LocalDate converter(String dataTexto) {
        if (!ValidadorUtil.isDataValida(dataTexto)) {
            throw new IllegalArgumentException("Formato de data inválido. Use dd/MM/yyyy.");
        }
        try {
            return LocalDate.parse(dataTexto, FORMATTER);
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException("Data inexistente no calendário: " + dataTexto);
        }
    }
}
