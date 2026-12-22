package exception;

public class CategoriaNaoPermitidaException extends RuntimeException {
    public CategoriaNaoPermitidaException(String message) {
        super(message);
    }
}
