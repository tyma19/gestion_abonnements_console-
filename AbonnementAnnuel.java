package transport.model;

public class AbonnementAnnuel extends Abonnement {

    public static final int DUREE_JOURS = 365;

    public AbonnementAnnuel(String code, double prix) {
        super(code, prix, DUREE_JOURS);
    }

    @Override
    public String getType() {
        return "Annuel";
    }
}
