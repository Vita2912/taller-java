package mx.taller.cuentas_api.exception;

public class MontoInvalidoException extends ReglaNegocioException {
    public MontoInvalidoException(String mensaje) {
        super(mensaje);
    }
}
