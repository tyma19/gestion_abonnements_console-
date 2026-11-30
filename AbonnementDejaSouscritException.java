package transport.exception;

public class AbonnementDejaSouscritException extends Exception {
    public AbonnementDejaSouscritException(String idUsager, String codeAbonnement) {
        super("L'usager " + idUsager + " a déjà souscrit l'abonnement " + codeAbonnement + ".");
    }
}
