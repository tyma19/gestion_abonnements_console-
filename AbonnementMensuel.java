package transport.model;

public class AbonnementMensuel extends Abonnement {

    public static final int DUREE_JOURS = 30;

    public AbonnementMensuel(String code, double prix) {
        super(code, prix, DUREE_JOURS);
    }

    @Override
    public String getType() {
        return "Mensuel";
    }
}
