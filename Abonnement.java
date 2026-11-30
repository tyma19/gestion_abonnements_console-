package transport.model;

import java.util.Objects;

public abstract class Abonnement {

    public static final int DUREE_MIN_JOURS = 7;

    private final String code;
    private double prix;
    private int dureeJours;

    protected Abonnement(String code, double prix, int dureeJours) {
        if (code == null || code.trim().isEmpty()) {
            throw new IllegalArgumentException("Le code de l'abonnement ne peut pas être vide.");
        }
        this.code = code.trim();
        setPrix(prix);
        setDureeJours(dureeJours);
    }

    public String getCode() {
        return code;
    }

    public double getPrix() {
        return prix;
    }

    public int getDureeJours() {
        return dureeJours;
    }

    public void setPrix(double prix) {
        if (prix <= 0) {
            throw new IllegalArgumentException("Le prix doit être strictement supérieur à 0.");
        }
        this.prix = prix;
    }

    private void setDureeJours(int dureeJours) {
        if (dureeJours < DUREE_MIN_JOURS) {
            throw new IllegalArgumentException(
                    "La durée doit être d'au moins " + DUREE_MIN_JOURS + " jours.");
        }
        this.dureeJours = dureeJours;
    }

    public double getPrixFinal() {
        return prix;
    }

    public abstract String getType();

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Abonnement)) return false;
        Abonnement autre = (Abonnement) o;
        return code.equals(autre.code);
    }

    @Override
    public int hashCode() {
        return Objects.hash(code);
    }

    @Override
    public String toString() {
        return String.format("%s [code=%s, prix=%.2f FCFA, durée=%d jours]",
                getType(), code, prix, dureeJours);
    }
}
