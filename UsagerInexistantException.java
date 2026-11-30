package transport.exception;

public class UsagerInexistantException extends Exception {
    public UsagerInexistantException(String idUsager) {
        super("Aucun usager avec l'identifiant : " + idUsager);
    }
}
