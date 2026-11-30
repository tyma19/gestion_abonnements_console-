package transport.exception;

public class LimiteAbonnementException extends Exception {
    public LimiteAbonnementException(String idUsager, int limite) {
        super("L'usager " + idUsager + " a atteint la limite de " + limite + " abonnements actifs.");
    }
}
